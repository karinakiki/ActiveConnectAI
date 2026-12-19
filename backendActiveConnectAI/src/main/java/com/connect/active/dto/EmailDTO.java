package com.connect.active.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Array;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class EmailDTO {

        private List<String> recipient;
        private String msgBody;
        private String subject;
        private String attachment;


}
