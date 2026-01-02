package com.appliaction.springbootkafka.controller;

import com.appliaction.springbootkafka.payloads.Employee;
import com.appliaction.springbootkafka.service.EmployeeKafkaProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/kafka/employee")
public class EmployeeController {

    private static Logger log = LoggerFactory.getLogger(EmployeeController.class);
    private EmployeeKafkaProducer employeeKafkaProducer;

    public EmployeeController(EmployeeKafkaProducer employeeKafkaProducer) {
        this.employeeKafkaProducer = employeeKafkaProducer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody Employee employee)
    {
        log.info("Started employee controller");
        employeeKafkaProducer.sendMessage(employee);
        return ResponseEntity.ok("Employee -> Message sent successfully");
    }
}
