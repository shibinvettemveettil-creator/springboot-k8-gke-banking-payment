package com.svv.bank_pyment_service.service;


import com.svv.bank_pyment_service.config.WebClientConfig;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class OrderServiceClient {

    private final WebClient orderClient;

    public OrderServiceClient(WebClient orderClient) {
        this.orderClient = orderClient;
    }

    public String getTest()
    {
        return orderClient.get()
                .uri("/test")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
