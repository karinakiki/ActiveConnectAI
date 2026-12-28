package com.connect.active.service.implementation;

import com.connect.active.config.EmailDetails;
import com.connect.active.entities.EmailTemplate;
import com.connect.active.service.interface_.EmailService;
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

    public EmailDetails build(EmailEnum type) throws IOException {
       return null;
    }
}

