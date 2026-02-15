package com.mail.server.Messages;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
public abstract class KafkaMailMessage {

    String toEmail;
    String subject;

}
