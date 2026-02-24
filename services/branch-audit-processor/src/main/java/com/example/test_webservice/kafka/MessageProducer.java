package com.example.test_webservice.kafka;

import com.example.test_webservice.model.Person; // Import the Person class
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class MessageProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public MessageProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper(); // Initialize ObjectMapper
    }

    // Update the method to accept a List<Person>
    public void sendMessage(String topic, List<Person> people) {
        for (Person person : people) {
            try {
                // Convert Person to JSON string
                String jsonMessage = objectMapper.writeValueAsString(person); 
                kafkaTemplate.send(topic, jsonMessage); // Send the JSON string to Kafka
            } catch (JsonProcessingException e) {
                e.printStackTrace(); // Handle exception (you might want to log this)
            }
        }
    }
}
