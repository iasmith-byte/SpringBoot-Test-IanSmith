package com.webdev.controller;
import com.webdev.models.DTO.ContactRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:4200") // Required for Angular
public class ContactController {

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/send")
    public void sendEmail(@RequestBody ContactRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ians1995@gmail.com");
        message.setTo("ians1995@gmail.com");
        message.setSubject("New Contact: " + request.firstName() + " " + request.lastName());
        message.setText("Message: " + request.message() + "\nFrom: " + request.email());

        mailSender.send(message);
    }
}
