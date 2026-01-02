package com.appliaction.springbootkafka.service;

import com.appliaction.springbootkafka.payloads.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class EmployeeKafkaProducer {

    private static Logger log = LoggerFactory.getLogger(EmployeeKafkaProducer.class);

    private KafkaTemplate<String, Employee> employeeKafkaTemplate;

    public EmployeeKafkaProducer(KafkaTemplate<String, Employee> employeeKafkaTemplate) {
        this.employeeKafkaTemplate = employeeKafkaTemplate;
    }

    public void sendMessage(Employee employee)
    {
        log.info("Producer - Employee - %s " + employee.toString());
        Message<Employee> message = MessageBuilder
                .withPayload(employee)
                .setHeader(KafkaHeaders.TOPIC, "employee")
                .build();

        employeeKafkaTemplate.send(message);
        log.info("Producer - Employee - Message sent successfully");
    }
}
