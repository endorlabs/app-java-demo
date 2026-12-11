package com.endor.cbom;

import java.security.Signature;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKeyFactory;

// CBOM QA fixture: Signature (java-crypto-signature), SecretKeyFactory (java-crypto-kdf)
// and KeyAgreement (java-crypto-keyagreement).
public class CbomSignatureAndKdfSamples {
  void signatures() throws Exception {
    Signature a = Signature.getInstance("SHA256withRSA"); // expect: name=RSA-SHA-256 status=quantum-vulnerable
    Signature b = Signature.getInstance("SHA1withRSA"); // expect: name=RSA-SHA-1 status=disallowed
    Signature c = Signature.getInstance("MD5withRSA"); // expect: name=RSA-MD5 status=disallowed
    Signature d = Signature.getInstance("SHA256withRSA/PSS"); // expect: name=RSASSA-PSS-SHA-256 status=quantum-vulnerable
    Signature e = Signature.getInstance("SHA384withECDSA"); // expect: name=ECDSA-SHA-384 status=quantum-vulnerable
    Signature f = Signature.getInstance("SHA256withECDSAinP1363Format"); // expect: name=ECDSA-SHA-256 status=quantum-vulnerable
    Signature g = Signature.getInstance("SHA256withDSA"); // expect: name=DSA-SHA-256 status=disallowed
    Signature h = Signature.getInstance("Ed25519"); // expect: name=Ed25519 status=quantum-vulnerable
    Signature i = Signature.getInstance("Ed448"); // expect: name=Ed448 status=quantum-vulnerable
    Signature j = Signature.getInstance("ML-DSA-65"); // expect: name=ML-DSA-65 status=approved
    Signature k = Signature.getInstance("SLH-DSA"); // expect: name=SLH-DSA status=approved
    Signature l = Signature.getInstance("NONEwithRSA"); // expect: name=NONEwithRSA status=quantum-vulnerable
  }

  void kdfs() throws Exception {
    SecretKeyFactory a = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256"); // expect: name=PBKDF2-HMAC-SHA-256 status=approved
    SecretKeyFactory b = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1"); // expect: name=PBKDF2-HMAC-SHA-1 status=legacy
    SecretKeyFactory c = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512"); // expect: name=PBKDF2-HMAC-SHA-512 status=approved
    SecretKeyFactory d = SecretKeyFactory.getInstance("PBEWithMD5AndDES"); // expect: name=PBE-MD5-DES status=disallowed
    SecretKeyFactory e = SecretKeyFactory.getInstance("PBEWithSHA1AndDESede"); // expect: name=PBE-SHA-1-3DES status=disallowed
    SecretKeyFactory f = SecretKeyFactory.getInstance("PBEWithHmacSHA256AndAES_256"); // expect: name=PBE-SHA-256-AES-256 status=approved
    SecretKeyFactory g = SecretKeyFactory.getInstance("DESede"); // expect: name=3DES status=disallowed
  }

  void agreements() throws Exception {
    KeyAgreement a = KeyAgreement.getInstance("ECDH"); // expect: name=ECDH status=quantum-vulnerable
    KeyAgreement b = KeyAgreement.getInstance("X25519"); // expect: name=X25519 status=quantum-vulnerable
    KeyAgreement c = KeyAgreement.getInstance("X448"); // expect: name=X448 status=quantum-vulnerable
    KeyAgreement d = KeyAgreement.getInstance("DH"); // expect: name=DH status=quantum-vulnerable
  }
}
