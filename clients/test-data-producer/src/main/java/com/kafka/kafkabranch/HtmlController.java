package com.kafka.kafkabranch;


import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

@Service  // Marks this class as a Spring-managed service
public class HtmlController {

    private final String urlString = "http://localhost:8081/testWebservice";
    private final String jsonData = "[{\"name\": \"John Doe\", \"age\": 30},{\"name\": \"Jane Smith\", \"age\": 25}]";

    public void test() {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(jsonData, headers);

        String response = restTemplate.exchange(
                urlString,
                HttpMethod.POST,
                entity,
                String.class
        ).getBody();

        System.out.println("Response: " + response);
    }
}
