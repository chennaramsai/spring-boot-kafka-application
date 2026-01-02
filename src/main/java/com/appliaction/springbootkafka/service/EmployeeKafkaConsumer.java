package com.appliaction.springbootkafka.service;

import com.appliaction.springbootkafka.payloads.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeKafkaConsumer {

    private static Logger log = LoggerFactory.getLogger(EmployeeKafkaConsumer.class);

    @KafkaListener(topics = "employee", groupId = "employee_group")
    public void consume(Employee employee)
    {
        log.info("Consumer - Employee - %s ", employee.toString());
    }
}
