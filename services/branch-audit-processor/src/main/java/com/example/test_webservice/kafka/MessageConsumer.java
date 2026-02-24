package com.example.test_webservice.kafka;

import com.example.test_webservice.model.Person; // Import the Person class
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageConsumer {

    private final List<Person> messages = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper(); // Initialize ObjectMapper

    @KafkaListener(topics = "test-topic", groupId = "test-group")
    public void listen(String message) {
        try {
            // Deserialize JSON string back to Person object
            Person person = objectMapper.readValue(message, Person.class);
            System.out.println("Received branch ");
            messages.add(person); // Store the received person object
        } catch (JsonProcessingException e) {
            e.printStackTrace(); // Handle exception
        }
    }

    public List<Person> getMessages() {
        return messages; // Return the list of person objects
    }
}