package com.endor.cbom;

import java.security.MessageDigest;
import javax.crypto.Cipher;

// CBOM QA fixture: crypto under src/test. MD4 and IDEA appear only here, so the CBOM shows
// whether test paths are scanned. The RFC says test paths are excluded by default (risk 1);
// the crypto linter on main has no such exclusion.
public class CbomTestPathSamples {
  void testOnly() throws Exception {
    MessageDigest a = MessageDigest.getInstance("MD4"); // expect: name=MD4 status=weak
    Cipher b = Cipher.getInstance("IDEA/CBC/PKCS5Padding"); // expect: name=IDEA-CBC status=legacy
  }
}
