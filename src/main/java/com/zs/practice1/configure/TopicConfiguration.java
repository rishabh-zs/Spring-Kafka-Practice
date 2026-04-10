package com.zs.practice1.configure;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.KafkaAdmin;


/**
 * The type Kafka config.
 */
@EnableKafka
@Configuration
public class TopicConfiguration {


    @Bean
    public KafkaAdmin kafkaAdmin(@Value("${spring.kafka.bootstrap-servers:localhost:9092,localhost:9094}") String bootstrapServers) {
        Map<String,Object> config=new HashMap<>();
        config.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG,bootstrapServers);
        return new KafkaAdmin(config);

    }

    @Bean
    public NewTopic topic1(){
        return TopicBuilder.name("TOPIC-1")
                .partitions(2)
                .replicas(2)
                .build();
    }

    @Bean
    public NewTopic topic2(){
        return TopicBuilder.name("TOPIC-2")
                .partitions(2)
                .replicas(2)
                .build();
    }

//    /**
//     * Consumer factory.
//     *
//     * @return the consumer factory
//     */
//    @Bean
//    public ConsumerFactory<String, String> consumerFactory()
//    {
//
//        Map<String, Object> config = new HashMap<>();
//
//        config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
//        config.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id");
//        config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
//        config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
//
//        return new DefaultKafkaConsumerFactory<>(config);
//    }

//    /**
//     * Concurrent kafka listener container factory concurrent kafka listener container factory.
//     *
//     * @return the concurrent Kafka listener container factory
//     */
//    @Bean
//    public ConcurrentKafkaListenerContainerFactory concurrentKafkaListenerContainerFactory()
//    {
//        ConcurrentKafkaListenerContainerFactory<String, String> factory = new ConcurrentKafkaListenerContainerFactory<>();
//        factory.setConsumerFactory(consumerFactory());
//        return factory;
//    }
}

