package com.zs.practice1.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerController {
    private static final Logger log = LoggerFactory.getLogger(ConsumerController.class);


    @KafkaListener(topics = {"TOPIC-1","TOPIC-2"}, groupId = "${spring.kafka.consumer.group-id1}")
    public void consume1(String message)
    {
        log.info("consume1 called");
        System.out.println("message form topic-1 and topic-2 = " + message);
    }

    @KafkaListener(topics={"TOPIC-2","TOPIC-3"} ,groupId = "${spring.kafka.consumer.group-id2}")
    public void consume2(String message){
        log.info("consume2 called");
        System.out.println("message from topic-2 and topic-3 = " + message);
    }
}
