package com.example.demo.controller;

import com.example.demo.model.ApiResponse;
import com.example.demo.service.ExternalApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @Autowired
    private ExternalApiService externalApiService;

    @GetMapping("/api/data")
    public ResponseEntity<ApiResponse> getData() {

        ApiResponse response = externalApiService.fetchData();

        if (response.isSuccess()) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        return new ResponseEntity<>(
                response,
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }
}
