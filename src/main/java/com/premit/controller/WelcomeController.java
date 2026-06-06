package com.premit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WelcomeController {
	
	@ResponseBody
	@RequestMapping("/welcome")
	public String printWelcomeMessage() {
		return "Welcome to spring web application";
	}
}
