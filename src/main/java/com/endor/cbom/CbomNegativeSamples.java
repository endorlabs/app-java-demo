package com.endor.cbom;

import java.net.URLEncoder;
import java.util.Base64;
import java.util.Map;
import org.apache.commons.codec.digest.DigestUtils;

// CBOM QA fixture: nothing in this file is cryptography. No line may produce a crypto
// record. Mentions of crypto APIs in comments and strings are deliberate:
// Cipher.getInstance("DES"), MessageDigest.getInstance("MD5"), SSLContext.getInstance("SSLv3")
public class CbomNegativeSamples {

  /** Javadoc that mentions Cipher.getInstance("RC4") and Signature.getInstance("SHA1withRSA"). */
  void encodings(byte[] data) throws Exception {
    String a = Base64.getEncoder().encodeToString(data);
    String b = URLEncoder.encode("Cipher.getInstance(\"RC4\")", "UTF-8");
    /* KeyPairGenerator.getInstance("RSA").initialize(512); */
    String c = "MessageDigest.getInstance(\"MD5\")";
  }

  void lookAlikes(Map<String, String> m) {
    m.get("MD5");
    FakeCrypto.getInstance("AES/ECB/NoPadding");
    Algorithm.HMAC256("not-auth0");
    boolean available = DigestUtils.isAvailable("SHA-256");
    new FakeProtocols().setEnabledProtocols(new String[] {"TLSv1"});
    new MyKeyPairGenerator();
  }

  void unrelatedProperties() {
    System.setProperty("user.timezone", "UTC");
    System.setProperty("https.proxyHost", "proxy.example.com");
  }

  static final class FakeCrypto {
    static Object getInstance(String transformation) {
      return transformation;
    }
  }

  // Same simple name as com.auth0.jwt.algorithms.Algorithm, different package.
  static final class Algorithm {
    static Object HMAC256(String s) {
      return s;
    }
  }

  static final class FakeProtocols {
    void setEnabledProtocols(String[] protocols) {}
  }

  static final class MyKeyPairGenerator {}
}
