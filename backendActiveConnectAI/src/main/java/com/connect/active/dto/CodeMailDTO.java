package com.connect.active.dto;

import com.connect.active.utils.EmailEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@AllArgsConstructor
public class CodeMailDTO {
    EmailEnum type;
    String to;
}