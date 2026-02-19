package com.springboot.taskify.todo;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	private JavaMailSender mailSender;
	
	 public EmailService(JavaMailSender mailSender) {
	        this.mailSender = mailSender;
	    }
    @Async
	public void sendEmail(String to, String subject, String body) {
		try {
	        System.out.println("EMAIL METHOD CALLED");

	        SimpleMailMessage message = new SimpleMailMessage();
	        message.setTo(to);
	        message.setSubject(subject);
	        message.setText(body);
	        message.setFrom("deepaktunder@gmail.com");

	        mailSender.send(message);

	        System.out.println("EMAIL SENT SUCCESSFULLY");

	    } catch (Exception e) {
	        System.out.println("EMAIL FAILED");
	        e.printStackTrace();
	    }
	}
}
