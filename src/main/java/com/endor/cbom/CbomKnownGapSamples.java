package com.endor.cbom;

import java.io.ByteArrayInputStream;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManagerFactory;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.engines.AESEngine;

// CBOM QA fixture: crypto that the Java crypto-inventory rules on main do NOT cover.
// No line has an expect comment. A CBOM gets nothing from this file today. Each "gap:"
// comment says what an ideal CBOM would record. If a later rule starts to match a line,
// the expect check fails and the gap list needs an update.
public class CbomKnownGapSamples {
  void notCovered(SSLSocket socket, byte[] key, byte[] iv, byte[] der) throws Exception {
    // gap: random number generator (CycloneDX primitive drbg)
    SecureRandom a = SecureRandom.getInstance("SHA1PRNG");
    SecureRandom b = SecureRandom.getInstance("DRBG");
    // gap: key and certificate handling (related-crypto-material, certificate)
    KeyFactory c = KeyFactory.getInstance("RSA");
    KeyStore d = KeyStore.getInstance("PKCS12");
    KeyStore e = KeyStore.getInstance("JKS");
    CertificateFactory f = CertificateFactory.getInstance("X.509");
    f.generateCertificate(new ByteArrayInputStream(der));
    TrustManagerFactory g = TrustManagerFactory.getInstance("PKIX");
    KeyManagerFactory h = KeyManagerFactory.getInstance("SunX509");
    // gap: key algorithm and key length from SecretKeySpec, GCM tag length
    SecretKeySpec i = new SecretKeySpec(key, "AES");
    GCMParameterSpec j = new GCMParameterSpec(96, iv);
    // gap: protocol cipher suites (CycloneDX protocolProperties.cipherSuites)
    socket.setEnabledCipherSuites(new String[] {"TLS_RSA_WITH_RC4_128_SHA"});
    // gap: Commons Codec instance API
    DigestUtils k = new DigestUtils("SHA-224");
  }

  void bouncyCastleFactories() {
    // gap: Bouncy Castle 1.73+ factory methods; the rules only match "new ...Engine()"
    Object a = AESEngine.newInstance();
    Object b = SHA256Digest.newInstance();
  }

  void cipherInit(Cipher c, javax.crypto.SecretKey k) throws Exception {
    // gap: the key size used at Cipher.init is not recorded
    c.init(Cipher.ENCRYPT_MODE, k);
  }
}
