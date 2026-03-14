package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringAutowiringDemoApplication {

    @Autowired
    private Student student;

    public static void main(String[] args) {
        SpringApplication.run(SpringAutowiringDemoApplication.class, args);
    }

    @PostConstruct
    public void run() {
        student.display();
    }
}