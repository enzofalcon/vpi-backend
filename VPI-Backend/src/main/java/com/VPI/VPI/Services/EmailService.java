package com.VPI.VPI.Services;

import com.VPI.VPI.Dtos.EmailView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmailService {
    @Autowired
    JavaMailSender javaMailSender;
    @Autowired
    TemplateEngine templateEngine;
    @Value("${mail.urlFront}")
    private String urlFront;

    public void sendMail(){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("notificacionesVPI@gmail.com");
        message.setTo("peter-126@hotmail.com");
        message.setSubject("Prueba ");
        message.setText("Esto es una prueba");

        javaMailSender.send(message);
    }

    public void sendEmailTemplate(EmailView emailView){
        MimeMessage message =  javaMailSender.createMimeMessage();
        try{
            MimeMessageHelper helper = new MimeMessageHelper( message,true);
            Context context = new Context();

            Map<String, Object> model = new HashMap<>();
            model.put("userName",emailView.getUserName());
            model.put("url",urlFront + emailView.getPasswordTemporal());
            context.setVariables(model);


            String htmlText= templateEngine.process("email-template",context);
            helper.setFrom(emailView.getMailFrom());
            helper.setTo(emailView.getMailTo());
            helper.setSubject(emailView.getSubject());
            helper.setText(htmlText,true);
            javaMailSender.send(message);
        }catch (MessagingException e){
            e.printStackTrace();
        }
    }
}
