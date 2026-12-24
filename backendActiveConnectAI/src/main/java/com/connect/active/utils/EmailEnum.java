package com.connect.active.utils;

import lombok.Getter;

@Getter
public enum EmailEnum {
    WELCOME("welcome"),
    RESET_PASS("reset_password"),
    EVENT_INVITE("event_invite"),
    VERIFY_CODE("code_verification"),
    AI_SENT("ai_message");

    private final String templateKey;
    EmailEnum(String templateKey) {
        this.templateKey = templateKey;
    }

}
