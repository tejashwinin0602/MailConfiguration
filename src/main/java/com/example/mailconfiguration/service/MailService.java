package com.example.mailconfiguration.service;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import com.example.mailconfiguration.entity.Mail;
import com.example.mailconfiguration.entity.MailConfiguration;
import com.example.mailconfiguration.repository.MailConfigurationRepository;
import com.example.mailconfiguration.repository.MailRepository;

@Service
public class MailService {

    @Autowired
    private MailRepository mailRepository;

    @Autowired
    private MailConfigurationRepository mailConfigurationRepository;

    public String sendMail(Mail mail) {

        /*try {

            MailConfiguration config = mailConfigurationRepository.findByStatus(1);
            if (config == null) {
                return "No active mail configuration found.";
            }
            JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
            mailSender.setHost("smtp.gmail.com");
            mailSender.setPort(587);
            mailSender.setUsername(config.getEmail());
            mailSender.setPassword(config.getAppPassword());
            Properties props = mailSender.getJavaMailProperties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
			
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setFrom(config.getEmail());
            simpleMailMessage.setTo(mail.getToEmail());
            if (mail.getCcEmail() != null && !mail.getCcEmail().trim().isEmpty()) {
                simpleMailMessage.setCc(mail.getCcEmail().split(","));
            }
            simpleMailMessage.setSubject("Mail From Spring Boot");
            simpleMailMessage.setText("Hello! This email is from Spring Boot.");
            mailSender.send(simpleMailMessage);
            mailRepository.save(mail);
            return "Mail Sent Successfully";
        } catch (Exception e) {
            return "Error while sending mail : " + e.getMessage();
        }
    }*/
    	try {
    	    MailConfiguration config = mailConfigurationRepository.findByStatus(1);
    	    if (config == null) {
    	        return "No active mail configuration found.";
    	    }
    	    JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
    	    mailSender.setHost("smtp.gmail.com");
    	    mailSender.setPort(587);
    	    mailSender.setUsername(config.getEmail());
    	    mailSender.setPassword(config.getAppPassword());
    	    Properties props = mailSender.getJavaMailProperties();
    	    props.put("mail.smtp.auth", "true");
    	    props.put("mail.smtp.starttls.enable", "true");
    	    MimeMessage message = mailSender.createMimeMessage();
    	    MimeMessageHelper helper = new MimeMessageHelper(message, true);
    	    helper.setFrom(config.getEmail());
    	    helper.setTo(mail.getToEmail());
    	    if (mail.getCcEmail() != null && !mail.getCcEmail().trim().isEmpty()) {
    	        helper.setCc(mail.getCcEmail().split(","));
    	    }
    	    helper.setSubject("Student Details");
    	    String htmlContent =
    	            "<html>"
    	            + "<body>"
    	            + "<p>Dear Sir/Madam,</p>"
    	            + "<p>Please find the student details below for your reference.</p>"
    	            + "<p>Kindly review the information.</p>"
    	            + "<br>"
    	            + "<h3>Student Details</h3>"
    	            + "<table border='1' cellpadding='8' cellspacing='0'>"
    	            + "<tr style='background-color:#f2f2f2;'>"
    	            + "<th>Student ID</th>"
    	            + "<th>Student Name</th>"
    	            + "<th>Phone Number</th>"    	            
    	            + "</tr>"
    	            + "<tr>"
    	            + "<td>" + mail.getstudentId() + "</td>"
    	            + "<td>" + mail.getstudentName() + "</td>"
    	            + "<td>" + mail.getphoneNumber() + "</td>"    	       
    	            + "</tr>"
    	            + "</table>"
    	            + "<br><br>"
    	            + "<b>Regards,</b><br>"
    	            + "Tejashwini.N"
    	            + "</body>"
    	            + "</html>";
    	    helper.setText(htmlContent, true);
    	    mailSender.send(message);
    	    mailRepository.save(mail);
    	    return "Mail Sent Successfully";
    	} catch (Exception e) {
    	    return "Error while sending mail : " + e.getMessage();
    	}
}
}