/*
 * Copyright (C) 2015 Red Hat, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.fabric8.kubernetes.client.internal;

import io.fabric8.kubernetes.client.KubernetesClientException;
import io.fabric8.kubernetes.client.RestoreSystemProperties;
import io.fabric8.kubernetes.client.utils.IOHelpers;
import io.fabric8.kubernetes.client.utils.Utils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateFactorySpi;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

@RestoreSystemProperties({
    "javax.net.ssl.trustStore",
    "javax.net.ssl.trustStorePassword",
    "javax.net.ssl.keyStore",
    "javax.net.ssl.keyStorePassword"
})
class CertUtilsTest {

  private static final String FABRIC8_STORE_PATH = Utils.filePath(CertUtilsTest.class.getResource("/ssl-test/fabric8-store"));
  private static final String FABRIC8_STORE_PASSPHRASE = "fabric8";

  @Test
  void handleReadOnlyJavaTrustStore() throws Exception {
    KeyStore system = CertUtils.loadTrustStore(null, "changeit".toCharArray());
    KeyStore trustStore = Mockito.spy(system);
    Mockito.doThrow(KeyStoreException.class).when(trustStore).setCertificateEntry(Mockito.anyString(), Mockito.any());
    KeyStore result = CertUtils.mergePemCertsIntoTrustStore(
        CertUtils.getInputStreamFromDataOrFile(null, "src/test/resources/ssl-test/multiple-certs.pem"), trustStore, true);

    assertNotSame(trustStore, result);
    assertThat(Collections.list(result.aliases()))
        .hasSizeGreaterThanOrEqualTo(2)
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-signer"))
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-service-serving-signer"));
  }

  @Test
  void handleReadOnlyTrustStoreWhenPkcs12IsNotAvailable() throws Exception {
    Provider[] originalProviders = Security.getProviders();
    String originalDefaultType = Security.getProperty("keystore.type");
    TestCertificateFactorySpi.delegate = CertificateFactory.getInstance("X509");
    TestProvider testProvider = new TestProvider();
    Security.addProvider(testProvider);
    KeyStore writableStore = KeyStore.getInstance("TESTKS");
    writableStore.load(null, null);
    KeyStore trustStore = Mockito.spy(writableStore);
    Mockito.doThrow(KeyStoreException.class).when(trustStore).setCertificateEntry(Mockito.anyString(), Mockito.any());
    try {
      for (Provider provider : originalProviders) {
        Security.removeProvider(provider.getName());
      }
      Security.setProperty("keystore.type", "TESTKS");
      assertThatExceptionOfType(KeyStoreException.class).isThrownBy(() -> KeyStore.getInstance("PKCS12"));

      KeyStore result = CertUtils.mergePemCertsIntoTrustStore(
          CertUtils.getInputStreamFromDataOrFile(null, "src/test/resources/ssl-test/multiple-certs.pem"), trustStore, true);

      assertNotSame(trustStore, result);
      assertThat(Collections.list(result.aliases()))
          .hasSizeGreaterThanOrEqualTo(2)
          .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-signer"))
          .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-service-serving-signer"));
    } finally {
      Security.removeProvider(testProvider.getName());
      Security.setProperty("keystore.type", originalDefaultType);
      for (int i = 0; i < originalProviders.length; i++) {
        Security.insertProviderAt(originalProviders[i], i + 1);
      }
      TestCertificateFactorySpi.delegate = null;
    }
  }

  @Test
  void loadingMultipleCertsFromSameFile() throws Exception {
    KeyStore ts = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/multiple-certs.pem", null, "changeit");

    assertThat(Collections.list(ts.aliases()))
        .hasSizeGreaterThanOrEqualTo(2)
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-signer"))
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-service-serving-signer"));
  }

  @Test
  void loadingMultipleCertsWithSameSubjectFromSameFile() throws Exception {
    KeyStore ts = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/nonunique-subject.pem", null, "changeit");

    assertTrue(ts.size() >= 2);
  }

  @Test
  void loadTrustStoreFromFileUsingConfigProperties() throws Exception {
    KeyStore trustStore = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/multiple-certs.pem", FABRIC8_STORE_PATH, FABRIC8_STORE_PASSPHRASE);

    assertThat(Collections.list(trustStore.aliases()))
        .hasSizeGreaterThanOrEqualTo(3)
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-signer"))
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-service-serving-signer"))
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("fabric8-in-store"));
    verifyFabric8InStore(trustStore);
  }

  @Test
  void loadTrustStoreFromFileUsingSystemProperties() throws Exception {
    System.setProperty("javax.net.ssl.trustStore", FABRIC8_STORE_PATH);
    System.setProperty("javax.net.ssl.trustStorePassword", FABRIC8_STORE_PASSPHRASE);

    KeyStore trustStore = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/multiple-certs.pem", null, null);

    assertEquals(3, trustStore.size());
    verifyFabric8InStore(trustStore);
  }

  @Test
  void loadKeyStoreFromFileUsingConfigProperties() throws Exception {
    KeyStore trustStore = CertUtils.createKeyStore(
        null, "src/test/resources/ssl-test/multiple-certs.pem",
        null, "src/test/resources/ssl-test/fabric8", "RSA", "changeit",
        FABRIC8_STORE_PATH, FABRIC8_STORE_PASSPHRASE);

    assertEquals(2, trustStore.size());
    verifyFabric8InStore(trustStore);
  }

  @Test
  void loadKeyStoreFromFileUsingSystemProperties() throws Exception {
    System.setProperty("javax.net.ssl.keyStore", FABRIC8_STORE_PATH);
    System.setProperty("javax.net.ssl.keyStorePassword", String.valueOf(FABRIC8_STORE_PASSPHRASE));

    String privateKeyPath = Utils.filePath(getClass().getResource("/ssl-test/fabric8"));
    String multipleCertsPath = Utils.filePath(getClass().getResource("/ssl-test/multiple-certs.pem"));

    KeyStore trustStore = CertUtils.createKeyStore(null, multipleCertsPath, null, privateKeyPath, "RSA", "changeit", null,
        null);

    assertEquals(2, trustStore.size());
    verifyFabric8InStore(trustStore);
  }

  @Test
  void getInputStreamFromDataOrFileShouldNotDecodedPEMAgain() throws IOException {
    // Given
    File certFile = new File(
        Objects.requireNonNull(getClass().getResource("/ssl-test/valid-non-base64-encoded-cert.pem")).getFile());
    String certData = new String(Files.readAllBytes(certFile.toPath()));

    // When
    InputStream inputStream = CertUtils.getInputStreamFromDataOrFile(certData, null);
    String certDataReadFromInputStream = IOHelpers.readFully(inputStream);

    // Then
    assertEquals(certData, certDataReadFromInputStream);
  }

  @Test
  void getInputStreamFromDataOrFileShouldDecodeBase64EncodedString() throws IOException {
    // Given
    String inputStr = "this is a test";
    String base64EncodedStr = Base64.getEncoder().encodeToString(inputStr.getBytes());

    // When
    InputStream inputStream = CertUtils.getInputStreamFromDataOrFile(base64EncodedStr, null);
    String certDataReadFromInputStream = IOHelpers.readFully(inputStream);

    // Then
    assertEquals(inputStr, certDataReadFromInputStream);
  }

  @Test
  void loadECkeys()
      throws InvalidKeySpecException, CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
    String privateKeyPath = Utils.filePath(getClass().getResource("/ssl-test/fabric8-ec.paired.key"));
    String certPath = Utils.filePath(getClass().getResource("/ssl-test/fabric8-ec.cert"));

    KeyStore trustStore = CertUtils.createKeyStore(null, certPath, null, privateKeyPath, "EC", "foo", null, null);

    assertEquals(1, trustStore.size());
  }

  @Test
  void loadECPrivateOnlyKey()
      throws InvalidKeySpecException, CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
    String privateKeyPath = Utils.filePath(getClass().getResource("/ssl-test/fabric8-ec.private-only.key"));
    String certPath = Utils.filePath(getClass().getResource("/ssl-test/fabric8-ec.cert"));

    KeyStore trustStore = CertUtils.createKeyStore(null, certPath, null, privateKeyPath, "EC", "foo", null, null);

    assertEquals(1, trustStore.size());
  }

  @Test
  void loadNothingError() {
    String privateKeyPath = Utils.filePath(getClass().getResource("/ssl-test/empty"));
    String certPath = Utils.filePath(getClass().getResource("/ssl-test/empty"));

    assertThatExceptionOfType(IOException.class)
        .isThrownBy(() -> CertUtils.createKeyStore(null, certPath, null, privateKeyPath, "EC", "foo", null, null))
        .withMessage("PEM is invalid: no begin marker");
  }

  @Test
  void loadUnknownError() {
    String privateKeyPath = Utils.filePath(getClass().getResource("/ssl-test/multiple-certs.p7b"));
    String certPath = Utils.filePath(getClass().getResource("/ssl-test/multiple-certs.p7b"));

    assertThatExceptionOfType(KubernetesClientException.class)
        .isThrownBy(() -> CertUtils.createKeyStore(null, certPath, null, privateKeyPath, "EC", "foo", null, null))
        .withMessageContaining("Invalid DER");
  }

  @Test
  void storeKeyFallbacksToDefault() throws Exception {
    // When
    final KeyStore result = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/multiple-certs.pem", null, "");
    // Then
    assertThat(Collections.list(result.aliases()))
        .hasSizeGreaterThanOrEqualTo(2)
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-signer"))
        .satisfiesOnlyOnce(alias -> assertThat(alias).contains("openshift-service-serving-signer"));
  }

  public static class TestProvider extends Provider {

    private static final long serialVersionUID = 1L;

    TestProvider() {
      super("TestNoPkcs12", "1.0", "Test provider without a PKCS12 KeyStore");
      put("CertificateFactory.X.509", TestCertificateFactorySpi.class.getName());
      put("CertificateFactory.X509", TestCertificateFactorySpi.class.getName());
      put("KeyStore.TESTKS", TestKeyStoreSpi.class.getName());
    }
  }

  public static class TestCertificateFactorySpi extends CertificateFactorySpi {

    static CertificateFactory delegate;

    @Override
    public Certificate engineGenerateCertificate(InputStream in) throws CertificateException {
      return delegate.generateCertificate(in);
    }

    @Override
    public Collection<? extends Certificate> engineGenerateCertificates(InputStream in) throws CertificateException {
      return delegate.generateCertificates(in);
    }

    @Override
    public CRL engineGenerateCRL(InputStream in) throws CRLException {
      throw new UnsupportedOperationException();
    }

    @Override
    public Collection<? extends CRL> engineGenerateCRLs(InputStream in) throws CRLException {
      throw new UnsupportedOperationException();
    }
  }

  public static class TestKeyStoreSpi extends KeyStoreSpi {

    private final Map<String, Certificate> certificates = new HashMap<>();

    @Override
    public Key engineGetKey(String alias, char[] password) {
      return null;
    }

    @Override
    public Certificate[] engineGetCertificateChain(String alias) {
      return null;
    }

    @Override
    public Certificate engineGetCertificate(String alias) {
      return certificates.get(alias);
    }

    @Override
    public Date engineGetCreationDate(String alias) {
      return null;
    }

    @Override
    public void engineSetKeyEntry(String alias, Key key, char[] password, Certificate[] chain) throws KeyStoreException {
      throw new KeyStoreException("Key entries are not supported");
    }

    @Override
    public void engineSetKeyEntry(String alias, byte[] key, Certificate[] chain) throws KeyStoreException {
      throw new KeyStoreException("Key entries are not supported");
    }

    @Override
    public void engineSetCertificateEntry(String alias, Certificate cert) {
      certificates.put(alias, cert);
    }

    @Override
    public void engineDeleteEntry(String alias) {
      certificates.remove(alias);
    }

    @Override
    public Enumeration<String> engineAliases() {
      return Collections.enumeration(new ArrayList<>(certificates.keySet()));
    }

    @Override
    public boolean engineContainsAlias(String alias) {
      return certificates.containsKey(alias);
    }

    @Override
    public int engineSize() {
      return certificates.size();
    }

    @Override
    public boolean engineIsKeyEntry(String alias) {
      return false;
    }

    @Override
    public boolean engineIsCertificateEntry(String alias) {
      return certificates.containsKey(alias);
    }

    @Override
    public String engineGetCertificateAlias(Certificate cert) {
      return certificates.entrySet().stream().filter(e -> e.getValue().equals(cert)).map(Map.Entry::getKey).findFirst()
          .orElse(null);
    }

    @Override
    public void engineStore(OutputStream stream, char[] password) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void engineLoad(InputStream stream, char[] password) throws IOException {
      if (stream != null) {
        throw new IOException("Loading is not supported");
      }
    }
  }

  private void verifyFabric8InStore(KeyStore trustStore)
      throws KeyStoreException, CertificateException, NoSuchAlgorithmException, IOException {

    Certificate certificate = trustStore.getCertificate("fabric8-in-store");
    assertNotNull(certificate);

    KeyStore storeWithCert = CertUtils.createTrustStore(
        null, "src/test/resources/ssl-test/fabric8.crt", null, "");
    String certificateAlias = storeWithCert.getCertificateAlias(certificate);
    assertNotNull(certificateAlias);
  }

}
