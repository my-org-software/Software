package com.example.software;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

/**
 * Utility class for sending email notifications using SMTP.
 * <p>
 * This class is designed to send plain text emails via a Gmail account.
 * The sender email and app password should be configured appropriately.
 * </p>
 */
public class EmailSender {
    Dotenv dotenv = Dotenv.configure()
            .directory("src/main/resources")
            .load();
    /**
     * The email address used as the sender.
     */
    private final String senderEmail = dotenv.get("EMAIL");;

    /**
     * The application password for the sender email.
     */
    private final String appPassword = dotenv.get("PASSWORD");

    /**
     * Sends an email to a specified recipient.
     * <p>
     * Configures SMTP properties for Gmail, authenticates using the sender's email and
     * application password, and sends a plain text email.
     * </p>
     *
     * @param to      the recipient's email address
     * @param subject the subject of the email
     * @param body    the plain text body of the email
     */
    public void sendEmail(String to, String subject, String body) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, appPassword);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);
            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
