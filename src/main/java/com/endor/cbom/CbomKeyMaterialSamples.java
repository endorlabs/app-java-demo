package com.endor.cbom;

import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

// CBOM QA fixture: crypto next to hard-coded key material. The values are fake. Neither the
// stored LinterResults nor the exported CBOM may contain "QA_FAKE_KEY_MATERIAL" (RFC risk 5:
// metadata only, never key bytes).
public class CbomKeyMaterialSamples {
  private static final byte[] FAKE_AES_KEY =
      "QA_FAKE_KEY_MATERIAL_AES_0123456".getBytes(StandardCharsets.UTF_8);
  private static final String FAKE_HMAC_KEY = "QA_FAKE_KEY_MATERIAL_HMAC_secret";

  byte[] encrypt(byte[] plaintext) throws Exception {
    Cipher c = Cipher.getInstance("AES/GCM/NoPadding"); // expect: name=AES-GCM status=approved
    c.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(FAKE_AES_KEY, "AES"));
    return c.doFinal(plaintext);
  }

  byte[] sign(byte[] data) throws Exception {
    Mac m = Mac.getInstance("HmacSHA512"); m.init(new SecretKeySpec(FAKE_HMAC_KEY.getBytes(StandardCharsets.UTF_8), "HmacSHA512")); // expect: name=HMAC-SHA-512 status=approved
    return m.doFinal(data);
  }
}
