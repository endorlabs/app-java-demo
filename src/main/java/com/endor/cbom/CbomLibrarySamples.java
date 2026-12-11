package com.endor.cbom;

import com.auth0.jwt.algorithms.Algorithm;
import com.nimbusds.jose.JWSAlgorithm;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.AESWrapEngine;
import org.bouncycastle.crypto.engines.BlowfishEngine;
import org.bouncycastle.crypto.engines.ChaCha7539Engine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.generators.DHKeyPairGenerator;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.generators.Ed25519KeyPairGenerator;
import org.bouncycastle.crypto.generators.RSAKeyPairGenerator;
import org.bouncycastle.pqc.crypto.mldsa.MLDSAKeyPairGenerator;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMKeyPairGenerator;

// CBOM QA fixture: crypto through libraries (java-crypto-commons-digest, java-crypto-jwt,
// java-crypto-bc-engine, java-crypto-bc-digest, java-crypto-bc-kpg).
public class CbomLibrarySamples {
  @SuppressWarnings("deprecation")
  void commonsCodec(byte[] data) {
    String a = DigestUtils.md5Hex(data); // expect: name=MD5 status=weak
    byte[] b = DigestUtils.sha256(data); // expect: name=SHA-256 status=approved
    java.security.MessageDigest c = DigestUtils.getSha1Digest(); // expect: name=SHA-1 status=weak
    String d = DigestUtils.sha512_256Hex(data); // expect: name=SHA-512/256 status=approved
    String e = DigestUtils.sha3_256Hex(data); // expect: name=SHA3-256 status=approved
    String f = DigestUtils.md2Hex(data); // expect: name=MD2 status=weak
    java.security.MessageDigest g = DigestUtils.getSha512_224Digest(); // expect: name=SHA-512/224 status=approved
  }

  @SuppressWarnings("deprecation")
  void jwt(String secret, RSAPublicKey rsa, ECPublicKey ec) {
    Object a = SignatureAlgorithm.HS256; // expect: name=HMAC-SHA-256 status=approved
    Object b = SignatureAlgorithm.NONE; // expect: name=none status=disallowed
    Object c = Jwts.SIG.RS256; // expect: name=RSA-SHA-256 status=quantum-vulnerable
    Object d = Jwts.SIG.EdDSA; // expect: name=EdDSA status=quantum-vulnerable
    Object e = JWSAlgorithm.ES256; // expect: name=ECDSA-P-256-SHA-256 status=quantum-vulnerable
    Object f = JWSAlgorithm.PS512; // expect: name=RSASSA-PSS-SHA-512 status=quantum-vulnerable
    Object g = JWSAlgorithm.ES256K; // expect: name=ECDSA-secp256k1-SHA-256 status=quantum-vulnerable
    Algorithm h = Algorithm.HMAC512(secret); // expect: name=HMAC-SHA-512 status=approved
    Algorithm i = Algorithm.RSA256(rsa, null); // expect: name=RSA-SHA-256 status=quantum-vulnerable
    Algorithm j = Algorithm.ECDSA384(ec, null); // expect: name=ECDSA-P-384-SHA-384 status=quantum-vulnerable
    Algorithm k = Algorithm.none(); // expect: name=none status=disallowed
  }

  @SuppressWarnings("deprecation")
  void bouncyCastleEngines() {
    Object a = new AESEngine(); // expect: name=AES status=approved
    Object b = new DESedeEngine(); // expect: name=3DES status=disallowed
    Object c = new RC4Engine(); // expect: name=RC4 status=disallowed
    Object d = new BlowfishEngine(); // expect: name=Blowfish status=weak
    Object e = new ChaCha7539Engine(); // expect: name=ChaCha20 status=approved
    Object f = new AESWrapEngine(); // expect: name=AES-KW status=approved
    Object g = new RSAEngine(); // expect: name=RSA status=quantum-vulnerable
    Object h = new org.bouncycastle.crypto.engines.DESEngine(); // expect: name=DES status=disallowed
  }

  void bouncyCastleDigests() {
    Object a = new SHA256Digest(); // expect: name=SHA-256 status=approved
    Object b = new MD5Digest(); // expect: name=MD5 status=weak
    Object c = new SHA1Digest(); // expect: name=SHA-1 status=weak
    Object d = new RIPEMD160Digest(); // expect: name=RIPEMD-160 status=legacy
    Object e = new SHA3Digest(256); // expect: name=SHA-3 status=approved
  }

  void bouncyCastleKeyPairGenerators() {
    Object a = new RSAKeyPairGenerator(); // expect: name=RSA status=quantum-vulnerable
    Object b = new ECKeyPairGenerator(); // expect: name=EC status=quantum-vulnerable
    Object c = new Ed25519KeyPairGenerator(); // expect: name=Ed25519 status=quantum-vulnerable
    Object d = new DHKeyPairGenerator(); // expect: name=DH status=quantum-vulnerable
    Object e = new MLKEMKeyPairGenerator(); // expect: name=ML-KEM status=approved
    Object f = new MLDSAKeyPairGenerator(); // expect: name=ML-DSA status=approved
  }
}
