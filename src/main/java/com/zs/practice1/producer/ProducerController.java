package com.zs.practice1.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class ProducerController {
    private static final Logger log = LoggerFactory.getLogger(ProducerController.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProducerController(KafkaTemplate<String,String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;

    }

    @PostMapping("sendMessage1/{message}")
    public String sendMessage(@PathVariable String message){
        log.info("/producer/sendMessage1/ endpoint called with message: {}",message);
        kafkaTemplate.send("TOPIC-1",message);
        return "Message sent to Kafka TOPIC-1: ";
    }

    @PostMapping("sendMessage2/{message}")
    public String sendMessage2(@PathVariable String message){
        log.info("/producer/sendMessage2/ endpoint called with message: {}",message);
        kafkaTemplate.send("TOPIC-2",message);
        return "Message sent to Kafka TOPIC-2: ";
    }

}
