//package direa.co.kr.tlsserver;
//
//import org.apache.coyote.http11.AbstractHttp11Protocol;
//import org.apache.tomcat.util.net.SSLHostConfig;
//import org.apache.tomcat.util.net.SSLHostConfigCertificate;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
//import org.springframework.boot.web.server.WebServerFactoryCustomizer;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//
//@Component
//public class TomcatTlsCustomizer implements WebServerFactoryCustomizer<TomcatServletWebServerFactory> {
//
//    @Value("${tls.version}")
//    private String tlsVersion;
//
//    @Override
//    public void customize(TomcatServletWebServerFactory factory) {
//
//        factory.addConnectorCustomizers(connector -> {
//            connector.setSecure(true);
//            connector.setScheme("https");
////            connector.setPort(8443);
//            connector.setPort(8498);
//            connector.setProperty("SSLEnabled", "true");
//            connector.setProperty("clientAuth", "false");
//
//            // set SSLHostConfig explicitly
//            SSLHostConfig sslHostConfig = new SSLHostConfig();
//            sslHostConfig.setProtocols(mapTlsVersion(tlsVersion)); // ⚠️ 핵심
//
//            // 인증서도 수동 등록 (Spring config에도 등록되어 있어야 함)
//            SSLHostConfigCertificate cert = new SSLHostConfigCertificate(sslHostConfig, SSLHostConfigCertificate.Type.RSA);
//            cert.setCertificateKeystoreFile("classpath:keystore.p12");
//            cert.setCertificateKeystorePassword("changeit");
//            sslHostConfig.addCertificate(cert);
//
//            System.out.println("🛡️ TLS 버전 제한: " + sslHostConfig.getProtocols());
//
//            connector.addSslHostConfig(sslHostConfig);
//        });
//    }
//
//    private String mapTlsVersion(String version) {
//        switch (version) {
//            case "1":
//                return "TLSv1";
//            case "1.1":
//                return "TLSv1.1";
//            case "1.2":
//                return "TLSv1.2";
//            case "1.3":
//                return "TLSv1.3";
//            default:
//                throw new IllegalArgumentException("Unsupported TLS version: " + version);
//        }
//    }
//}