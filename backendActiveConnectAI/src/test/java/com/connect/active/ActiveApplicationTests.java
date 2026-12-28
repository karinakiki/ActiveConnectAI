package com.connect.active;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.service.interface_.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ActiveApplicationTests {

	@Autowired
	UserService userService;
	@Test
	void contextLoads() {
	}

	@Test
	void loginUser()
	{
		String name = "Alexandra";
		String surname="Floroiu";
		String email = "alexandra@example.com";
		String password = "password123";
		LocalDate bdate = LocalDate.of(2002, 1, 1);
		LoginUserDTO dto = new LoginUserDTO(
				email,
				password
				);

		assertTrue(userService.loginUser(dto));
	}
}
