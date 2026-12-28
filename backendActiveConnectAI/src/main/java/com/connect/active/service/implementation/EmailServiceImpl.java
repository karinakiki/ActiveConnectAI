package com.connect.active.service.implementation;

import com.connect.active.config.EmailDetails;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.utils.EmailEnum;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String sender;
    @Autowired
    private EmailTemplateService templateService;
    @Override
    public String sendSimpleMail(EmailDetails details) {
        return "";
    }

    @Override
    public String sendEmail(EmailEnum type) throws IOException {
        return "";
    }
    @Override
    public String sendMail(EmailEnum type, String to) throws IOException, NoSuchAlgorithmException {
        System.out.println(1);
        EmailTemplateService templateService = new EmailTemplateService(new ObjectMapper());
        System.out.println(2);
        EmailDetails details = templateService.build(type);

        try {
            MimeMessage mailMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mailMessage, true, "UTF-8");

            helper.setFrom(sender, "Active Connect");
            helper.setTo(details.getRecipient());
            helper.setSubject(details.getSubject());
            helper.setText(details.getMsgBody(), details.getHtml());

            System.out.println(details);

            javaMailSender.send(mailMessage);
            return "Mail sent";

        }catch (Exception e) {

            return e.getMessage();
        }
        }
    @Override
    public String sendMail(EmailEnum type, String to, String subject, String text) throws IOException, NoSuchAlgorithmException {
        EmailTemplateService templateService = new EmailTemplateService(new ObjectMapper());
        EmailDetails details = templateService.build(type);
        String safeSubject = HtmlUtils.htmlEscape(subject, "UTF-8");
        String safeText = HtmlUtils.htmlEscape(text, "UTF-8")
                .replace("\r\n", "\n")
                .replace("\n", "<br>");
        String plain = details.getMsgBody()
                .replace("{{subject}}", subject)
                .replace("{{message}}", text);
        String html = details.getHtml()
                .replace("{{subject}}", safeSubject)
                .replace("{{message}}", safeText);
        try {

            MimeMessage mailMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mailMessage, true, "UTF-8");

            helper.setFrom(sender, "Active Connect");
            helper.setTo(to);
            helper.setSubject(subject);

            helper.setText(text, html);

            javaMailSender.send(mailMessage);
            return "Mail sent";
        } catch (Exception e) {
            e.printStackTrace();
            return "Mail failed: " + e.getMessage();
        }
    }

    @Override
    public void sendMailCode(EmailEnum type, String email, String code)
            throws MessagingException, IOException {
        EmailDetails details = templateService.build(type, codeValues(code));

        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(sender, "Active Connect");
        helper.setTo(email);
        helper.setSubject(details.getSubject());
        helper.setText(details.getMsgBody(), details.getHtml());
        javaMailSender.send(message);
    }

    private Map<String, String> codeValues(String code) {
        Map<String, String> values = new HashMap<>();
        values.put("sentCode", code);    // code_verification
        values.put("resetCode", code);   // reset_password
        for (int i = 0; i < code.length(); i++) {
            values.put("d" + (i + 1), String.valueOf(code.charAt(i)));
        }
        return values;
    }

    @Override
    public String sendMailWithAttachment(EmailDetails details) {
        return "";
    }

}
