package com.endor.cbom;

import static java.security.MessageDigest.getInstance;

import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

// CBOM QA fixture: hard cases. The expect comments state the IDEAL result, so a failure
// here is a finding to triage (a rule limitation or a bug), not a broken fixture.
public class CbomEdgeCaseSamples {
  private static final String[] PROTOCOLS = {"TLSv1.2"};

  void spellings() throws Exception {
    Cipher a = Cipher.getInstance("aes/gcm/nopadding"); // expect: name=AES-GCM status=approved
    Cipher b = Cipher.getInstance("AES_256/GCM/NoPadding"); // expect: name=AES-256-GCM status=approved
    Cipher c = Cipher.getInstance("AES" + "/GCM/NoPadding"); // expect: name=AES-GCM status=approved
  }

  void twoCallsOnOneLine() throws Exception {
    Cipher a = Cipher.getInstance("DES"); Cipher b = Cipher.getInstance("RC2"); // expect: name=DES-ECB status=disallowed; name=RC2-ECB status=weak
  }

  void crossFileConstants() throws Exception {
    Cipher a = Cipher.getInstance(CbomCryptoConstants.CIPHER); // expect: name=AES-GCM status=approved
    MessageDigest b = MessageDigest.getInstance(CbomCryptoConstants.DIGEST); // expect: name=SHA-512 status=approved
  }

  void staticImport() throws Exception {
    MessageDigest a = getInstance("SHA-512/224"); // expect: name=SHA-512/224 status=approved
  }

  void chainedInitialize() throws Exception {
    KeyPairGenerator.getInstance("RSA").initialize(2048); // expect: name=RSA-2048 status=quantum-vulnerable
  }

  void protocolsFromConstantsAndReturnValues(SSLSocket socket, SSLContext ctx) {
    socket.setEnabledProtocols(PROTOCOLS); // expect: name=TLSv1.2 status=approved
    ctx.getDefaultSSLParameters().setProtocols(new String[] {"TLSv1.3"}); // expect: name=TLSv1.3 status=approved
  }

  void localClassWithCryptoName() {
    // Ideal: nothing. MD5Digest here is a local class, not Bouncy Castle.
    new MD5Digest();
  }

  static final class MD5Digest {}
}
