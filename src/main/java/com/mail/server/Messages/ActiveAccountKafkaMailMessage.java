package com.mail.server.Messages;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ActiveAccountKafkaMailMessage extends KafkaMailMessage{

    String username;
    String activationLink;
    int minutes;
    Long empId;

    public String getMessageBody() {
        return """
                <!DOCTYPE html>
                <html>
                <body style="margin:0; padding:0; background-color:#f4f6f8; font-family: Arial, sans-serif;">
                
                    <div style="max-width:600px; margin:40px auto; background:#ffffff;
                                padding:30px; border-radius:8px; box-shadow:0 2px 6px rgba(0,0,0,0.1);">
                
                        <h2 style="color:#2c3e50; margin-bottom:10px;">
                            Activate your account 🚀
                        </h2>
                
                        <p style="font-size:14px; color:#555;">
                            Hi <b>%s</b>,
                        </p>
                
                        <p style="font-size:14px; color:#555; line-height:1.6;">
                            Thanks for signing up! Please confirm your email address by clicking
                            the button below.
                        </p>
                
                        <div style="text-align:center; margin:30px 0;">
                            <a href="%s"
                               style="
                                   background-color:#4CAF50;
                                   color:#ffffff;
                                   padding:14px 24px;
                                   text-decoration:none;
                                   border-radius:6px;
                                   font-weight:bold;
                                   display:inline-block;">
                                Activate Account
                            </a>
                        </div>
                
                        <p style="font-size:13px; color:#777;">
                            ⏳ This link will expire in <b>%d minutes</b>.
                        </p>
                
                        <p style="font-size:13px; color:#999; margin-top:30px;">
                            If you did not create this account, you can safely ignore this email.
                        </p>
                
                        <hr style="margin:30px 0; border:none; border-top:1px solid #eee;">
                
                        <p style="font-size:11px; color:#aaa; text-align:center;">
                            © 2026 Your Company. All rights reserved.
                        </p>
                
                    </div>
                
                </body>
                </html>
                """.formatted(username, activationLink, minutes);
    }
}
