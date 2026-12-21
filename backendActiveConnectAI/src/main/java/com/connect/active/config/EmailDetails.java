package com.connect.active.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailDetails {

    private String recipients;
    private String recipient;
    private String msgBody;
    private String html;
    private String subject;
    private List<String> attachments;
}