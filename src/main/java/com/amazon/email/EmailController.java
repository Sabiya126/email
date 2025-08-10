package com.amazon.email;

import java.io.PrintStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.mail.internet.MimeMessage;

@RestController
public class EmailController {
	@Autowired
	JavaMailSender jsmi;
@PostMapping("/sendemail")
public ResponseEntity<?> sendEmail(@RequestBody Email e){
	
	MimeMessage mm =jsmi.createMimeMessage();
	MimeMessageHelper mmh =new MimeMessageHelper(mm);
	
	try {
		mmh.setTo(e.getEmail());
		mmh.setSubject("you got a eamil");
		mmh.setText("this msg send my mano");
		jsmi.send(mm);
	}catch(Exception e1) {
		e1.printStackTrace();
		
	}
	return ResponseEntity.status(HttpStatus.OK).body("email send successfully");
}
}

