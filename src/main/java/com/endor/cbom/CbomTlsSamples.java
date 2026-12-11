package com.endor.cbom;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;

// CBOM QA fixture: protocols set in code (java-crypto-sslcontext, java-crypto-tls-protocols).
// Each protocol in a list becomes its own record.
public class CbomTlsSamples {
  void contexts() throws Exception {
    SSLContext a = SSLContext.getInstance("TLSv1.3"); // expect: name=TLSv1.3 status=approved
    SSLContext b = SSLContext.getInstance("TLSv1.2"); // expect: name=TLSv1.2 status=approved
    SSLContext c = SSLContext.getInstance("TLSv1"); // expect: name=TLSv1.0 status=disallowed
    SSLContext d = SSLContext.getInstance("TLSv1.1"); // expect: name=TLSv1.1 status=disallowed
    SSLContext e = SSLContext.getInstance("SSLv3"); // expect: name=SSLv3 status=disallowed
    SSLContext f = SSLContext.getInstance("TLS"); // expect: name=TLS status=unknown
    SSLContext g = SSLContext.getInstance("DTLSv1.2"); // expect: name=DTLSv1.2 status=approved
  }

  void enabledProtocols(SSLSocket socket, SSLServerSocket server, SSLEngine engine, SSLParameters params) {
    socket.setEnabledProtocols(new String[] {"TLSv1.2", "TLSv1.3"}); // expect: name=TLSv1.2 status=approved; name=TLSv1.3 status=approved
    server.setEnabledProtocols(new String[] {"TLSv1.3"}); // expect: name=TLSv1.3 status=approved
    engine.setEnabledProtocols(new String[] {"TLSv1.2", "SSLv2Hello"}); // expect: name=TLSv1.2 status=approved; name=SSLv2Hello status=legacy
    params.setProtocols(new String[] {"TLSv1.1"}); // expect: name=TLSv1.1 status=disallowed
  }

  void systemProperties() {
    System.setProperty("jdk.tls.client.protocols", "TLSv1,TLSv1.2"); // expect: name=TLSv1.0 status=disallowed; name=TLSv1.2 status=approved
    System.setProperty("jdk.tls.server.protocols", "TLSv1.3"); // expect: name=TLSv1.3 status=approved
    System.setProperty("https.protocols", "SSLv3,TLSv1.2"); // expect: name=SSLv3 status=disallowed; name=TLSv1.2 status=approved
  }
}
