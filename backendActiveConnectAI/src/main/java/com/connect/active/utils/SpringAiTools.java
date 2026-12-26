package com.connect.active.utils;

import com.connect.active.entities.Event;
import com.connect.active.entities.User;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.implementation.EmailServiceImpl;
import com.connect.active.service.interface_.EventService;
import com.connect.active.service.interface_.UserService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import static com.connect.active.utils.EmailEnum.AI_SENT;
import static com.connect.active.utils.EmailEnum.VERIFY_CODE;

@Component
public class SpringAiTools {
    private final EmailServiceImpl emailService;
    @Autowired
    UserService userService;
    @Autowired
    EventService eventService;

    public SpringAiTools(EmailServiceImpl emailService) {
        this.emailService = emailService;
    }

    @Tool(description = "Returns the current date and time. The time changes constantly, so "
            + "call this EVERY time the user asks about the time or says now, today or tomorrow. "
            + "Never reuse a time from earlier messages.")
    String getCurrentDateTime() {
        System.out.println("getCurrentDateTime() called");
        return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
    }
    @Tool(description = "Set a user alarm for the given time, provided in ISO-8601 format")
    void setAlarm(String time) {
        LocalDateTime alarmTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        System.out.println("Alarm set for " + alarmTime);
    }
    @Tool(description = "This tool is being used to send mails to a provided person")
    void sendMail(String receiver, String subject, String body ) throws IOException, NoSuchAlgorithmException {
        System.out.println("I am sending the mail");
        emailService.sendMail(AI_SENT, receiver, subject, body);
    }
    @Tool(description = "This tool is used to create events in the database and send invites to the users friednds in the message inbox")
    void createEvent(String eventName, String description, String date, String location, int nr_of_people)
    {
        User user = new User(1, "Alexandra","Floroiu", "email@example", "password", LocalDate.now());
        System.out.println("User created successfully");
        Event event = new Event(eventName, description, user, date, location, nr_of_people);
        eventService.saveEvent(event);
        System.out.println(event);
    }
    @Tool(description = "This tool is used t get the users info from the database,if the user is inexistent please send a correspoding message")
    User getUserDetails(String name)
    {
        System.out.println("name"+name);
        System.out.println(">>> TOOL getUserDetails param=[" + name + "]");
        User user = userService.getUserData(name);
        System.out.println("Name from Database"+user.getName());
        return user;
    }
}
