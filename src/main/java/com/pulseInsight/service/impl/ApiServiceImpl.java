package com.pulseInsight.service.impl;

import com.pulseInsight.dto.requestModel.Post;
import com.pulseInsight.service.ApiService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class ApiServiceImpl implements ApiService {

    private final RestTemplate restTemplate;

    public ApiServiceImpl(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @Async
    public void getPostById(int id){
        try {
            String url = "https://jsonplaceholder.typicode.com/posts/" + id;
            int i = 0;
            while (i < 1000000) {
                i++;
            }
            Thread.sleep (Duration.ofMinutes (1));
            System.out.println ("start " + LocalDateTime.now ());
            restTemplate.getForObject (url, Post.class);
            System.out.println ("end " + LocalDateTime.now ());
        } catch (Exception e) {
            //throw new RuntimeException (e);
        }

    }

}
