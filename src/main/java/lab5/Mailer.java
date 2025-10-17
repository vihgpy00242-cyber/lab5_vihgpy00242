package lab5;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class Mailer {
    public static void send(String from, String to, String subject, String body) {
        // Thông số kết nối Gmail
        Properties props = new Properties();
        props.setProperty("mail.smtp.auth", "true");
        props.setProperty("mail.smtp.starttls.enable", "true");
        props.setProperty("mail.smtp.host", "smtp.gmail.com");
        props.setProperty("mail.smtp.port", "587");

        // Đăng nhập Gmail
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                String username = "your-gmail@gmail.com"; // Thay bằng email Gmail của bạn
                String password = "your-app-password"; // Thay bằng App Password của Gmail
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Tạo email
            MimeMessage mail = new MimeMessage(session);
            mail.setFrom(new InternetAddress(from));
            mail.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            mail.setSubject(subject, "UTF-8");
            mail.setText(body, "UTF-8", "html");
            mail.setReplyTo(mail.getFrom());

            // Gửi email
            Transport.send(mail);
            System.out.println("Email sent successfully to " + to);
        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }
}
