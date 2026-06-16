package com.contactjpa.contactjpa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.contactjpa.contactjpa.dto.ContactsDto;
import com.contactjpa.services.ContactService;

@SpringBootApplication(scanBasePackages="com.contactjpa.services")
@EntityScan(basePackages="com.contactjpa.contactjpa.entity")
@EnableJpaRepositories(basePackages="com.contactjpa.repository")
public class ContactjpaApplication implements CommandLineRunner {

	@Autowired
	ContactService contactService;
	
	
	public static void main(String[] args) {
		SpringApplication.run(ContactjpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		List<ContactsDto> dtoContactList =  contactService.getAllContacts();
		for(ContactsDto dto :dtoContactList ) {
			System.out.println(dto);
		}
		
	}



	
}
