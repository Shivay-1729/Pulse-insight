package com.pulseInsight.controller;


import com.pulseInsight.config.NotSecure;
import com.pulseInsight.service.ApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final ApiService apiService;

    public ApiController(ApiService apiService) {
        this.apiService = apiService;
    }
    @GetMapping("/posts/{id}")
    @NotSecure
    public void getPost(@PathVariable int id) {
         apiService.getPostById(id);
    }


}
