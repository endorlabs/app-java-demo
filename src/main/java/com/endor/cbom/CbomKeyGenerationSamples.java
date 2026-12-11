package com.endor.cbom;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;

// CBOM QA fixture: KeyGenerator (java-crypto-keygen, java-crypto-keygen-size) and
// KeyPairGenerator (java-crypto-keypairgen, java-crypto-keypairgen-param). When the key
// size is set, the init/initialize line is reported, not the getInstance line.
public class CbomKeyGenerationSamples {
  void symmetricSized() throws Exception {
    KeyGenerator a = KeyGenerator.getInstance("AES");
    a.init(256); // expect: name=AES-256 status=approved
    KeyGenerator b = KeyGenerator.getInstance("AES");
    b.init(128, new SecureRandom()); // expect: name=AES-128 status=approved
    KeyGenerator c = KeyGenerator.getInstance("AES");
    c.init(192); // expect: name=AES-192 status=approved
    KeyGenerator d = KeyGenerator.getInstance("AES");
    d.init(512); // expect: name=AES-512 status=unknown
    KeyGenerator e = KeyGenerator.getInstance("HmacSHA256");
    e.init(64); // expect: name=HMAC-SHA-256 status=weak
  }

  void symmetricUnsized(int bits) throws Exception {
    KeyGenerator a = KeyGenerator.getInstance("HmacSHA384"); // expect: name=HMAC-SHA-384 status=approved
    KeyGenerator b = KeyGenerator.getInstance("DESede"); // expect: name=3DES status=disallowed
    KeyGenerator c = KeyGenerator.getInstance("RC2"); // expect: name=RC2 status=weak
    KeyGenerator d = KeyGenerator.getInstance("AES");
    d.init(bits); // expect: name=AES status=approved unresolved=size
  }

  SecretKey symmetricChained() throws Exception {
    return KeyGenerator.getInstance("ChaCha20").generateKey(); // expect: name=ChaCha20 status=approved
  }

  void rsa() throws Exception {
    KeyPairGenerator a = KeyPairGenerator.getInstance("RSA");
    a.initialize(2048); // expect: name=RSA-2048 status=quantum-vulnerable
    KeyPairGenerator b = KeyPairGenerator.getInstance("RSA");
    b.initialize(1024, new SecureRandom()); // expect: name=RSA-1024 status=weak
    KeyPairGenerator c = KeyPairGenerator.getInstance("RSA");
    c.initialize(new RSAKeyGenParameterSpec(4096, RSAKeyGenParameterSpec.F4)); // expect: name=RSA-4096 status=quantum-vulnerable
    KeyPairGenerator d = KeyPairGenerator.getInstance("RSASSA-PSS");
    d.initialize(3072); // expect: name=RSASSA-PSS-3072 status=quantum-vulnerable
  }

  void ellipticCurves() throws Exception {
    KeyPairGenerator a = KeyPairGenerator.getInstance("EC");
    a.initialize(new ECGenParameterSpec("secp384r1")); // expect: name=EC-P-384 status=quantum-vulnerable
    KeyPairGenerator b = KeyPairGenerator.getInstance("EC");
    b.initialize(256); // expect: name=EC-P-256 status=quantum-vulnerable
    KeyPairGenerator c = KeyPairGenerator.getInstance("EC");
    ECGenParameterSpec weakCurve = new ECGenParameterSpec("secp192r1");
    c.initialize(weakCurve); // expect: name=EC-P-192 status=weak
    KeyPairGenerator d = KeyPairGenerator.getInstance("EC");
    d.initialize(new ECGenParameterSpec("secp256k1")); // expect: name=EC-secp256k1 status=quantum-vulnerable
  }

  void otherPublicKey(BigInteger p, BigInteger g) throws Exception {
    KeyPairGenerator a = KeyPairGenerator.getInstance("DSA");
    a.initialize(2048); // expect: name=DSA-2048 status=disallowed
    KeyPairGenerator b = KeyPairGenerator.getInstance("DH");
    b.initialize(new DHGenParameterSpec(3072, 256)); // expect: name=DH-3072 status=quantum-vulnerable
    KeyPairGenerator c = KeyPairGenerator.getInstance("DH");
    c.initialize(new DHParameterSpec(p, g, 256)); // expect: name=DH status=quantum-vulnerable unresolved=param
  }

  void unsized() throws Exception {
    KeyPairGenerator a = KeyPairGenerator.getInstance("Ed25519"); // expect: name=Ed25519 status=quantum-vulnerable
    KeyPairGenerator b = KeyPairGenerator.getInstance("X25519"); // expect: name=X25519 status=quantum-vulnerable
    KeyPairGenerator c = KeyPairGenerator.getInstance("ML-KEM-768"); // expect: name=ML-KEM-768 status=approved
    KeyPairGenerator d = KeyPairGenerator.getInstance("ML-KEM-1024"); // expect: name=ML-KEM-1024 status=approved
    KeyPairGenerator e = KeyPairGenerator.getInstance("ML-DSA-87"); // expect: name=ML-DSA-87 status=approved
  }

  KeyPair chained() throws Exception {
    return KeyPairGenerator.getInstance("EC").generateKeyPair(); // expect: name=EC status=quantum-vulnerable
  }
}
