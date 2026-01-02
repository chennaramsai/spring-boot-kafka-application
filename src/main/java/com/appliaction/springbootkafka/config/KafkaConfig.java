package com.appliaction.springbootkafka.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    private static Logger log = LoggerFactory.getLogger(KafkaConfig.class);
    @Bean
    public NewTopic getStudentTopicName() {
        log.info("Creating topic");
        return TopicBuilder.name("student")
                .build();
    }

    @Bean
    public NewTopic getEmployeeTopicName() {
        log.info("Creating topic");
        return TopicBuilder.name("employee")
                .build();
    }
}
