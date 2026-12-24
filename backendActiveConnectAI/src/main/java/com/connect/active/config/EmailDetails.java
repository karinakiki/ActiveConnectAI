package com.connect.active.config;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmailDetails {

    private String recipients;
    private String recipient;
    private String msgBody;
    private String html;
    private String subject;
    private List<String> attachments;
}