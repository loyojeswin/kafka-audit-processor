package com.example.test_webservice;

import com.example.test_webservice.kafka.MessageConsumer;
import com.example.test_webservice.kafka.MessageProducer;
import com.example.test_webservice.model.Person;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/testWebservice")
public class TestWebserviceController {

    private final MessageProducer messageProducer;
    private final MessageConsumer messageConsumer;

    public TestWebserviceController(MessageProducer messageProducer, MessageConsumer messageConsumer) {
        this.messageProducer = messageProducer;
        this.messageConsumer = messageConsumer;
    }

    @PostMapping
    public String testWebservice(@RequestBody List<Person> people) {
        messageProducer.sendMessage("test-topic", people);
        return "Messages sent to Kafka topic: " + people;
    }

    @GetMapping("/getMessages")
    public List<Person> getMessages() {
    	
        return messageConsumer.getMessages(); // Return the list of messages
    }
}
