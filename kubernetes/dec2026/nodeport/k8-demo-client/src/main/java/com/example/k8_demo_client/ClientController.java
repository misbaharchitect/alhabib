package com.example.k8_demo_client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class ClientController {
    private final RestClient restClient;

    public ClientController(@LoadBalanced RestClient.Builder builder, @Value("${server.url}") String serverUrl) {
        System.out.println("**********************************");
        System.out.println("serverUrl: " + serverUrl);
        this.restClient = builder.baseUrl(serverUrl).build();
    }

    @GetMapping
    public String getHelloClient() {
        System.out.println("Client is called for Hello");
        return "Hello from Client";
    }

    @GetMapping("/server")
    public String getHelloClientFromServer() {
        System.out.println("Client is calling SERVER for Hello");
        String response = restClient.get().retrieve().body(String.class);
        System.out.println("Response received from SERVER as: " + response);
        return response;
    }

    @GetMapping("/server/{userName}")
    public String getHelloClientUserFromServer(@PathVariable String userName) {
        System.out.println("Client is calling User-SERVER for Hello");
        String response = restClient.get().uri(userName).retrieve().body(String.class);
        System.out.println("Response received from User-SERVER as: " + response);
        return response;
    }
}
