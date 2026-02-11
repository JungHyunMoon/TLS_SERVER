package direa.co.kr.tlsserver;

import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

@RestController
public class EchoController {

    @RequestMapping("/TLS")
    public ResponseEntity<Object> echo(HttpServletRequest request, @RequestBody(required = false) byte[] body) throws Exception {
        Map<String, Object> response = new HashMap<>();

        // 기본 요청 정보
        response.put("method", request.getMethod());
        response.put("path", request.getRequestURI());
        response.put("query", request.getQueryString());

        // 요청 헤더
        Map<String, String> headers = new HashMap<>();
        Enumeration<String> names = request.getHeaderNames();
        while (names.hasMoreElements()) {
            String name = names.nextElement();
            headers.put(name, request.getHeader(name));
        }
        response.put("headers", headers);

        // 요청 바디
        if (body != null && body.length > 0) {
            String bodyText = new String(body, "UTF-8");
            response.put("body", bodyText);
        }

        // TLS 프로토콜 정보 추출
        Object sslSessionObj = request.getAttribute("jakarta.servlet.request.ssl_session");
        if (sslSessionObj instanceof SSLSession) {
            SSLSession sslSession = (SSLSession) sslSessionObj;
            response.put("tlsProtocol", sslSession.getProtocol()); // 예: TLSv1.3
        } else {
            response.put("tlsProtocol", "unknown");
        }

        return ResponseEntity.ok(response);
    }
}