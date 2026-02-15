package com.mail.server.Services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${MAIL_USERNAME}")
    String fromEmail;

    public String sendEmail(String to, String subject, String text) throws MessagingException {
        System.out.println("Sending email to: " + to);


        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, "utf-8");

        mimeMessageHelper.setFrom(fromEmail);
        mimeMessageHelper.setTo(to);
        mimeMessageHelper.setSubject(subject);
        mimeMessageHelper.setText(text, true);


//        SimpleMailMessage mimeMailMessage = new SimpleMailMessage();
//        mimeMailMessage.setFrom(fromEmail);
//        mimeMailMessage.setTo(to);
//        mimeMailMessage.setSubject(subject);
//        mimeMailMessage.setText(text);
        javaMailSender.send(mimeMessage);

        return "K";
    }
}
