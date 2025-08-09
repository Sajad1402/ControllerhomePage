package com.sajdwani.springRestBywani;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerHomePage {
	@RequestMapping("/")
	public String homePage() {
		return "Welcome to HomePage";
	}
	@RequestMapping("/dashboard")
	public String dashboard() {
		return "welcome to Dashboard";
	}
	@RequestMapping("/login")
	public String login() {
		return "You are loggedIn";
	}
	@RequestMapping("/logout")
	public String logout() {
		return "You are loggedout";
	}
}
 