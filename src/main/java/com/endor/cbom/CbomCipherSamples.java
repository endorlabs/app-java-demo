package com.endor.cbom;

import java.security.Security;
import javax.crypto.Cipher;

// CBOM QA fixture: javax.crypto.Cipher transformations (rule java-crypto-cipher).
// An "expect:" comment names the registry records the line must produce
// ("name=X status=Y", records separated by "; "). A line without one must produce nothing.
public class CbomCipherSamples {
  private static final String TRANSFORMATION = "AES/GCM/NoPadding";

  void literals() throws Exception {
    Cipher gcm = Cipher.getInstance("AES/GCM/NoPadding"); // expect: name=AES-GCM status=approved
    Cipher ecb = Cipher.getInstance("AES"); // expect: name=AES-ECB status=weak
    Cipher cbc = Cipher.getInstance("AES/CBC/PKCS5Padding"); // expect: name=AES-CBC status=approved
    Cipher ctr = Cipher.getInstance("AES/CTR/NoPadding"); // expect: name=AES-CTR status=approved
    Cipher ccm = Cipher.getInstance("AES/CCM/NoPadding"); // expect: name=AES-CCM status=approved
    Cipher des = Cipher.getInstance("DES/ECB/PKCS5Padding"); // expect: name=DES-ECB status=disallowed
    Cipher tdes = Cipher.getInstance("DESede/CBC/PKCS5Padding"); // expect: name=3DES-CBC status=disallowed
    Cipher rc4 = Cipher.getInstance("ARCFOUR"); // expect: name=RC4 status=disallowed
    Cipher blowfish = Cipher.getInstance("Blowfish/CBC/PKCS5Padding"); // expect: name=Blowfish-CBC status=weak
    Cipher chacha = Cipher.getInstance("ChaCha20-Poly1305"); // expect: name=ChaCha20-Poly1305 status=approved
  }

  void rsa() throws Exception {
    Cipher oaep = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding"); // expect: name=RSA-OAEP status=quantum-vulnerable
    Cipher pkcs1 = Cipher.getInstance("RSA/ECB/PKCS1Padding"); // expect: name=RSA-PKCS1v1.5 status=disallowed
    Cipher bare = Cipher.getInstance("RSA"); // expect: name=RSA-PKCS1v1.5 status=disallowed
    Cipher raw = Cipher.getInstance("RSA/ECB/NoPadding"); // expect: name=RSA-raw status=weak
  }

  void providers() throws Exception {
    Cipher named = Cipher.getInstance("AES/GCM/NoPadding", "SunJCE"); // expect: name=AES-GCM status=approved
    Cipher object = Cipher.getInstance("DESede", Security.getProvider("SunJCE")); // expect: name=3DES-ECB status=disallowed
    Cipher qualified = javax.crypto.Cipher.getInstance("AES/OFB/NoPadding"); // expect: name=AES-OFB status=approved
  }

  void constants() throws Exception {
    Cipher c = Cipher.getInstance(TRANSFORMATION); // expect: name=AES-GCM status=approved
    String local = "AES/CFB/NoPadding";
    Cipher d = Cipher.getInstance(local); // expect: name=AES-CFB status=approved
  }

  void multiLine() throws Exception {
    Cipher c = Cipher.getInstance( // expect: name=AES-CBC status=approved
        "AES/CBC/NoPadding");
  }

  void dynamic(java.util.Properties cfg) throws Exception {
    // Unresolved: stored as a LinterResult, but dropped from the CBOM (no name).
    Cipher c = Cipher.getInstance(cfg.getProperty("cipher")); // expect: status=unknown unresolved=alg
  }
}
