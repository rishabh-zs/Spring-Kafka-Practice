package com.zs.practice1.configure;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;


/**
 * The type Kafka config.
 */
@EnableKafka
@Configuration
public class TopicConfiguration {


    /**
     * Kafka admin kafka admin.
     *
     * @param bootstrapServers the bootstrap servers
     * @return the kafka admin
     */
    @Bean
    public KafkaAdmin kafkaAdmin(@Value("${spring.kafka.bootstrap-servers:localhost:9092,localhost:9094}") String bootstrapServers) {
        Map<String,Object> config=new HashMap<>();
        config.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG,bootstrapServers);
        return new KafkaAdmin(config);

    }

    /**
     * Topic 1 new topic.
     *
     * @return the new topic
     */
    @Bean
    public NewTopic topic1(){
        return TopicBuilder.name("TOPIC-1")
                .partitions(2)
                .replicas(2)
                .build();
    }

    /**
     * Topic 2 new topic.
     *
     * @return the new topic
     */
    @Bean
    public NewTopic topic2(){
        return TopicBuilder.name("TOPIC-2")
                .partitions(2)
                .replicas(2)
                .build();
    }

    /**
     * Topic 3 new topic.
     *
     * @return the new topic
     */
    @Bean
    public NewTopic topic3(){
        return TopicBuilder.name("TOPIC-3")
                .partitions(2)
                .replicas(2)
                .build();
    }
}

