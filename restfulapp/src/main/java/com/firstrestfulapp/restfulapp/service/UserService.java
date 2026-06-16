package com.firstrestfulapp.restfulapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstrestfulapp.restfulapp.repository.UserRepository;

@Service
public class UserService {

@Autowired
UserRepository userRepository;
	

public void authenticate() {
}
	
}
