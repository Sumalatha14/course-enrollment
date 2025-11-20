package com.example.student_registration.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class Emailservice {
	@Autowired
	JavaMailSender javaMailSender;

	public void sendverificationlink(String email, String token) {
		String subject="verify your email";
		String link="http://localhost:80/api/verify?token="+token;
		String Body="click here to verify:"+link;
		
		SimpleMailMessage mailMessage=new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject(subject);
		mailMessage.setText(Body);
		
		javaMailSender.send(mailMessage);
		
	}

}
