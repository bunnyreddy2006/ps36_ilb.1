package com.booksphere.book.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/info")
@CrossOrigin(origins = "*")
public class InstanceInfoController {

    @Value("${server.port:8092}")
    private String configuredPort;

    @GetMapping
    public Map<String, Object> getInstanceInfo(HttpServletRequest request) {
        int localPort = request.getLocalPort();
        Map<String, Object> info = new HashMap<>();
        info.put("service", "booksphere-book-service");
        info.put("configuredPort", configuredPort);
        info.put("activePort", localPort > 0 ? localPort : Integer.parseInt(configuredPort));
        info.put("instanceId", "booksphere-book-service:" + (localPort > 0 ? localPort : configuredPort));
        info.put("status", "UP");
        info.put("loadBalancerType", "Spring Cloud Round-Robin LoadBalancer");
        info.put("timestamp", Instant.now().toString());
        return info;
    }
}
