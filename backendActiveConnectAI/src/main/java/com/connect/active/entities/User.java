package com.connect.active.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@Entity(name = "users")
@AllArgsConstructor
@Getter
@Setter
public class User {
    @Id
    private int id;
    private String name;
    private String forname;
}
