package com.example.mailconfiguration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.mailconfiguration.entity.Mail;
import com.example.mailconfiguration.service.MailService;

@RestController
@CrossOrigin("*")
public class MailController {

    @Autowired
    private MailService mailService;

    @PostMapping("/")
    public String sendMail(@RequestBody Mail mail) {

        return mailService.sendMail(mail);
    }
}