package com.firstrestfulapp.restfulapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {



	@PostMapping("Authenticate")
	public String autheticate(@RequestParam("username") String username, @RequestParam("password") String password) {
		if (username.equals("aman")  && password.equals("aman123") ) {
			return "true";
		} else
			return "false";
	}
}
