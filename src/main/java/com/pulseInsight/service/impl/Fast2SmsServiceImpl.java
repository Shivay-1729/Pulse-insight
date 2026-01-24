package com.pulseInsight.service.impl;
import com.pulseInsight.service.SmsService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
 class Fast2SmsServiceImpl implements SmsService {

    private static final String API_KEY = "DShBYb8XvCZV7Os9HUtrJkd3mzowxG420MAIPipEa6jfQWc1eLOHltymGYeMrCbVcI3EaKR59zDkiT8s";

     public void sendOtp(String mobile, String otp) throws IOException, InterruptedException {

        String url = "https://www.fast2sms.com/dev/bulkV2" +
                "?authorization=" + API_KEY +
                "&route=otp" +
                "&variables_values=" + otp +
                "&flash=0" +
                "&numbers=" + mobile;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("cache-control", "no-cache")
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
    }
}

