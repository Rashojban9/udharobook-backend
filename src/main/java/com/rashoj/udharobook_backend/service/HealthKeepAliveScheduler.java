package com.rashoj.udharobook_backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
@Slf4j
@Component
public class HealthKeepAliveScheduler {
    private final RestClient restClient;
    private final String healthUrl;

    public HealthKeepAliveScheduler(
            @Value("${app.keep-alive.url:http://localhost:8080/api/public/health}") String healthUrl) {
        this.restClient = RestClient.create();
        this.healthUrl = healthUrl;
    }

    @Scheduled(fixedRateString = "${app.keep-alive.interval-ms:600000}")
    public void pingHealth() {
        try {
            String body = restClient.get()
                    .uri(healthUrl)
                    .retrieve()
                    .body(String.class);
            log.debug("Keep-alive ping to {} succeeded: {}", healthUrl, body);
        } catch (Exception ex) {
            log.warn("Keep-alive ping to {} failed: {}", healthUrl, ex.getMessage());
        }
    }
}
