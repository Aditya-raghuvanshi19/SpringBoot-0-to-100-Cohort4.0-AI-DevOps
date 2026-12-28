package com.week5.SecurityApp.SecurityApplication;

import com.week5.SecurityApp.SecurityApplication.entities.User;
import com.week5.SecurityApp.SecurityApplication.services.JwtService;
import net.minidev.json.JSONUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecurityApplicationTests {


	@Autowired
	private JwtService jwtService;

//	@Test
//	void contextLoads() {
//
//		User user = new User(4L, "aditya@gmail.com", "1234", "Aditya");
//
//		String token = jwtService.generateAccessToken(user);
//
//		System.out.println(token);

//	Long id = jwtService.getUserIdFromToken(token);
//	System.out.println(id);
//
//		Long id = jwtService.getUserIdFromToken("eyJhbGciOiJIUzM4NCJ9" +
//				".eyJzdWIiOiI0IiwiZW1haWwiOiJhbnVqQGdtYWlsLmNvbSIsInJvbGVzIjpbIlVTRVIiLCJBRE1JTiJdLCJpYXQiOjE3MjE2NTMyNTgsImV4cCI6MTcyMTY1MzMxOH0.fhjAtKv56iN9XsyPxNh6V3rr6Eds9LuWVkqklcRQNzgTq7GY-46TG2LFvyDshiZe");
//
//		System.out.println(id);
//
//	}

}
