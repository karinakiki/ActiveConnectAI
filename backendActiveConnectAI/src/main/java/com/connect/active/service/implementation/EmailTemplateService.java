package com.connect.active.service.implementation;

import com.connect.active.config.EmailDetails;
import com.connect.active.entities.EmailTemplate;
import com.connect.active.utils.EmailEnum;
import com.connect.active.utils.SecureRandomNumberGenerator;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmailTemplateService {
    private final Map<String, EmailTemplate> templates;
    public EmailTemplateService(ObjectMapper mapper) throws IOException {
        var res  = new ClassPathResource("email-templates.json");
        templates = mapper.readValue(res.getInputStream(), new TypeReference<>() {
        });
    }
    public EmailDetails build (EmailEnum type, String to) throws NoSuchAlgorithmException {
        EmailTemplate t = templates.get(type.getTemplateKey());
        if(t==null){
            System.out.println(t);
            throw new IllegalArgumentException("No template found");
        }
        String code = String.format("%06d", SecureRandomNumberGenerator.generateSecureRandom());
        Map<String, String> vars = new HashMap<>();
        vars.put("sentCode", code);
        for (int i = 0; i < code.length(); i++) {
            vars.put("d" + (i + 1), String.valueOf(code.charAt(i)));
        }
        System.out.println("COD: [" + code + "]  VARS: " + vars);
        return new EmailDetails(
                t.from(),              // recipients
                to,                    // recipient
                fill(t.text(), vars),  // msgBody
                fill(t.html(), vars),  // html
                t.subject(),           // subject
                t.attachments()        // attachments
        );
    }
    private String fill(String text, Map<String ,String> vars)
    {
        for(var e: vars.entrySet())
            text = text.replace("{{"+e.getKey()+"}}", e.getValue());
        return text;
    }
}

