package com.endor.cbom;

import java.security.MessageDigest;
import javax.crypto.Mac;

// CBOM QA fixture: MessageDigest (java-crypto-digest) and Mac (java-crypto-mac).
// SHA-384 is reserved for CbomScaleSamples, so do not use it here.
public class CbomDigestAndMacSamples {
  void digests() throws Exception {
    MessageDigest a = MessageDigest.getInstance("SHA-256"); // expect: name=SHA-256 status=approved
    MessageDigest b = MessageDigest.getInstance("MD5"); // expect: name=MD5 status=weak
    MessageDigest c = MessageDigest.getInstance("SHA1"); // expect: name=SHA-1 status=weak
    MessageDigest d = MessageDigest.getInstance("SHA-1"); // expect: name=SHA-1 status=weak
    MessageDigest e = MessageDigest.getInstance("SHA-224"); // expect: name=SHA-224 status=approved
    MessageDigest f = MessageDigest.getInstance("SHA-512"); // expect: name=SHA-512 status=approved
    MessageDigest g = MessageDigest.getInstance("SHA-512/256"); // expect: name=SHA-512/256 status=approved
    MessageDigest h = MessageDigest.getInstance("SHA3-256"); // expect: name=SHA3-256 status=approved
    MessageDigest i = MessageDigest.getInstance("MD2"); // expect: name=MD2 status=weak
    MessageDigest j = MessageDigest.getInstance("RIPEMD160", "BC"); // expect: name=RIPEMD-160 status=legacy
    MessageDigest k = MessageDigest.getInstance("SM3", "BC"); // expect: name=SM3 status=unknown
  }

  void macs() throws Exception {
    Mac a = Mac.getInstance("HmacSHA256"); // expect: name=HMAC-SHA-256 status=approved
    Mac b = Mac.getInstance("HmacSHA1"); // expect: name=HMAC-SHA-1 status=legacy
    Mac c = Mac.getInstance("HmacMD5"); // expect: name=HMAC-MD5 status=weak
    Mac d = Mac.getInstance("HmacSHA512"); // expect: name=HMAC-SHA-512 status=approved
    Mac e = Mac.getInstance("HmacSHA3-256"); // expect: name=HMAC-SHA3-256 status=approved
    Mac f = Mac.getInstance("AESCMAC", "BC"); // expect: name=AES-CMAC status=approved
  }
}
