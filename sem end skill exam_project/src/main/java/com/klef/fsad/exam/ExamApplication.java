package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Date;

@SpringBootApplication
public class ExamApplication implements CommandLineRunner {

    @Autowired
    private TicketService service;

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Ticket t = new Ticket();
        t.setName("Bug Issue");
        t.setStatus("Open");
        t.setDate(new Date());

        service.insertTicket(t);
        service.updateTicket("Updated Issue", "Closed", 1);
    }
}