package com.hamidi.activity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class UserValidationService {

    private static final String USER_SERVICE_ID = "USER-SERVICE";

    private final DiscoveryClient discoveryClient;
    private final RestClient restClient = RestClient.builder().build();

    public boolean validateUser(Long userId) {
        try {
            ServiceInstance userService = discoveryClient.getInstances(USER_SERVICE_ID)
                    .stream()
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("User service is not available in Eureka registry"));

            return Boolean.TRUE.equals(restClient.get()
                    .uri(userService.getUri() + "/api/v1/users/{userId}/validate", userId)
                    .retrieve()
                    .body(Boolean.class));
        } catch (HttpStatusCodeException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new RuntimeException(String.format("User with id %s not found", userId));
            } else if (ex.getStatusCode() == HttpStatus.BAD_REQUEST) {
                throw new RuntimeException(String.format("Invalid request from user id %s", userId));
            }
            throw new RuntimeException("Error communicating with User Service: " + ex.getMessage(), ex);
        } catch (Exception ex) {
            throw new RuntimeException("Failed to validate user due to an unexpected error. Ensure user-service is running and registered in Eureka.", ex);
        }
    }
}
