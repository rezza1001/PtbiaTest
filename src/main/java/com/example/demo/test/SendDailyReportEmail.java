package com.example.demo.test;

import java.io.File;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

public class SendDailyReportEmail {

  
    public static void run(){
        try {
            GenerateFullReportPDF.buildPDF();
            sendEmail();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendEmail() throws Exception {
        // Email config
         final String username = "isibox25@gmail.com";
        final String password = "usei fals etxf qguz";
        final String from = "isibox25@gmail.com";
        final String to = "rezza.dev@gmail.com";
        final String host = "smtp.gmail.com";
        final int port = 587;

        // Email content
        String subject = "[KimBIA] Daily FX & Commodity Report";
        String htmlBody = "<h2>Summary of today’s exchange rates and commodity prices</h2>"
                + "<ul>"
                + "<li><b>USD/IDR (Spot):</b> 14,900</li>"
                + "<li><b>Palm Oil Price (BIA/PO SC O):</b> 900 USD/ton</li>"
                + "</ul>"
                + "<h3>Key correlation results:</h3>"
                + "<p>The correlation coefficient between USD/IDR and Palm Oil Price (BIA/PO SC O) over the past year is <b>-0.85</b> (strong negative correlation).</p>"
                + "<h3>Forecast insights:</h3>"
                + "<p>Palm oil price (BIA/PO SC O) is forecasted to remain in the range of 910–920 USD/ton for the next quarter.</p>"
                + "<p>Please see the attached full report with visualizations.</p>";

        // Path to your report file (e.g., PDF, ZIP, etc.)
        String attachmentPath = "File_report.pdf"; // Change to your file

        // Set properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        // Auth session
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        // Compose message
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(
                Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);

        // HTML body part
        MimeBodyPart htmlPart = new MimeBodyPart();
        htmlPart.setContent(htmlBody, "text/html; charset=utf-8");

        // Attachment part
        MimeBodyPart attachPart = new MimeBodyPart();
        attachPart.attachFile(new File(attachmentPath));

        // Multipart for body + attachment
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(htmlPart);
        multipart.addBodyPart(attachPart);

        message.setContent(multipart);

        // Send email
        Transport.send(message);

        System.out.println("Email sent successfully.");
       
    }
}