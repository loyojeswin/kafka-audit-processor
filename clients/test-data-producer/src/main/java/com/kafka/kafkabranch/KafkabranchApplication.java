package com.kafka.kafkabranch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkabranchApplication {

    private final HtmlController htmlController;

    @Autowired  // Spring will inject the HtmlController bean here
    public KafkabranchApplication(HtmlController htmlController) {
        this.htmlController = htmlController;
    }

    public static void main(String[] args) {
        SpringApplication.run(KafkabranchApplication.class, args);
    }

    // Call the test() method from the HtmlController after application starts
    public void run(String... args) {
        htmlController.test();
    }
}
