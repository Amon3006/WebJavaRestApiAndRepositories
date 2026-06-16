package com.contactjpa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.contactjpa.contactjpa.dto.ContactsDto;

@Service
public interface ContactService {
	public List<ContactsDto> getAllContacts();
	public ContactsDto  getContactById(Integer id);
	public void addNewContact(ContactsDto dtoContact);
}
