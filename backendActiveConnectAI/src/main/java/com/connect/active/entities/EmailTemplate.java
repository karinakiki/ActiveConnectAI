package com.connect.active.entities;

import java.util.List;

public record EmailTemplate(String from, String subject, String text, String html, List<String> attachments) {
}
