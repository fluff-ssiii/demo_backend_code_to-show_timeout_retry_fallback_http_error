package com.example.demo.service;

import com.example.demo.model.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalApiService {

    private static final String API_URL = "https://httpstat.us/500";   //to show timeout
    //private static final String API_URL = "https://jsonplaceholder.typicode.com/posts/1";  //correct api url


    @Autowired
    private RestTemplate restTemplate;

    public ApiResponse fetchData() {

        int retries = 2;

        while (retries >= 0) {
            try {
                ResponseEntity<Object> response =
                        restTemplate.getForEntity(API_URL, Object.class);

                if (response.getStatusCode().is2xxSuccessful()) {
                    return new ApiResponse(
                            true,
                            "Data fetched successfully",
                            response.getBody()
                    );
                }

                throw new RuntimeException("Server error");

            } catch (ResourceAccessException ex) {
                retries--;
                System.out.println("Timeout occurred. Retrying... remaining: " + retries);

                if (retries < 0) {
                    return new ApiResponse(
                            false,
                            "Request timed out. Service not responding.",
                            null
                    );
                }

            } catch (Exception ex) {
                retries--;
                System.out.println("Server error. Retrying... remaining: " + retries);

                if (retries < 0) {
                    return new ApiResponse(
                            false,
                            "Service unavailable. Showing fallback response.",
                            null
                    );
                }
            }
        }

        return new ApiResponse(
                false,
                "Service unavailable after retries",
                null
        );
    }
}