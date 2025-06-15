package de.altamedfrankfurt.websitemonitor.observer;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.Properties;

public class UserSubscriber implements Observer {
    private final String recipientEmail;

    // Sender (SMTP) details
    private static final String SENDER_EMAIL = "test@altamedfrankfurt.de";
    private static final String SENDER_PASSWORD = "RjAqiqSdBSJVAUphc3Wk"; // <-- update this!
    private static final String SMTP_HOST = "w01fb70d.kasserver.com";
    private static final int SMTP_PORT = 587;

    public UserSubscriber(String email) {
        this.recipientEmail = email;
    }

    @Override
    public void update(String websiteUrl, String message) {
        sendEmailNotification(websiteUrl, message);
    }

    private void sendEmailNotification(String websiteUrl, String message) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", String.valueOf(SMTP_PORT));

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
            }
        });

        try {
            Message mimeMessage = new MimeMessage(session);
            mimeMessage.setFrom(new InternetAddress(SENDER_EMAIL));
            mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
            mimeMessage.setSubject("Website Update Detected");
            mimeMessage.setText("An update was detected for " + websiteUrl + ":\n\n" + message);

            Transport.send(mimeMessage);
            System.out.println("Email sent to " + recipientEmail);
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }

    public String getEmail() {
        return recipientEmail;
    }
}
