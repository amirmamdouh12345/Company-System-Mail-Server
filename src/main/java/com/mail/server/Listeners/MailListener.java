package com.mail.server.Listeners;


import com.mail.server.JWT.JwtService;
import com.mail.server.Messages.ActiveAccountKafkaMailMessage;
import com.mail.server.Messages.KafkaMailMessage;
import com.mail.server.Services.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class MailListener {

    ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    MailService mailService;

    @Autowired
    JwtService jwtService;

    @KafkaListener(
            topics = "mail-body",
            groupId = "mail-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(
            String message,
            Acknowledgment ack
    ) {
        try {
            System.out.println("Received: " + message);
            ActiveAccountKafkaMailMessage mailMessage = objectMapper.readValue(message, ActiveAccountKafkaMailMessage.class);

            String body="";
            // business logic
            if(mailMessage instanceof ActiveAccountKafkaMailMessage activeAccountKafkaMailMessage){
                assert activeAccountKafkaMailMessage.getActivationLink() != null;
                assert activeAccountKafkaMailMessage.getToEmail() != null;
                assert activeAccountKafkaMailMessage.getSubject() != null;

                Map<String ,Object> claims = new HashMap<>();
                claims.put("empId", (Long)activeAccountKafkaMailMessage.getEmpId());
                String token = jwtService.generateToken(activeAccountKafkaMailMessage.getSubject(), claims);

                System.out.println("token: " + token);
                jwtService.extractClaims(token).forEach((k,v) -> System.out.println(k + " = " + v));
                activeAccountKafkaMailMessage.setActivationLink("http://localhost:8080/employees/activate?token="+token);
                body= activeAccountKafkaMailMessage.getMessageBody(); 

            }

           String result = mailService.sendEmail(mailMessage.getToEmail(),mailMessage.getSubject(),body);
            System.out.println("result: " + result);
            ack.acknowledge(); // commit offset


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            // log / retry / send to DLT
        }
    }


}
