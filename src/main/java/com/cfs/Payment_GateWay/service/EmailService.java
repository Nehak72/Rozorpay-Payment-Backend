package com.cfs.Payment_GateWay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    public void sendEmail(String toEmail, String name, String course, Double amount) {

        System.out.println("EMAIL SERVICE CALLED");
        System.out.println("Sending email to: " + toEmail);

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Payment Successful - " + course);
        mailMessage.setText(
                "Hi " + name + ",\n\n" +
                        "Thank you for enrolling in " + course + ".\n" +
                        "Amount Paid: ₹" + amount + "\n\n" +
                        "We are looking forward to seeing you in live class.\n\n" +
                        "Team Spark 3.0"
        );

        javaMailSender.send(mailMessage);

        System.out.println("EMAIL SENT SUCCESSFULLY");
    }

    }

