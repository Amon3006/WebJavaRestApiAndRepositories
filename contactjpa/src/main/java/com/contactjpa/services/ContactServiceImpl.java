package com.contactjpa.services;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contactjpa.contactjpa.dto.ContactsDto;
import com.contactjpa.contactjpa.entity.Contacts;
import com.contactjpa.repository.ContactRepository;


@Service
public class ContactServiceImpl implements ContactService {

	@Autowired
	ContactRepository contactRepo;
	
	
	
	@Override
	public List<ContactsDto> getAllContacts() {
		Iterator<Contacts> iter = contactRepo.findAll().iterator();
		
		ArrayList<ContactsDto> contactList = new ArrayList<>();
		while(iter.hasNext()) {
			ContactsDto contactDto = new ContactsDto();
			BeanUtils.copyProperties(iter.next(),contactDto);
			contactList.add(contactDto);
		}
		return contactList;
	}

	@Override
	public ContactsDto getContactById(Integer id) {
		Optional<Contacts> optContact = contactRepo.findById(id);
		ContactsDto dtoContact = new ContactsDto();
		BeanUtils.copyProperties(optContact.get(), dtoContact);
		return dtoContact;
	}

	@Override
	public void addNewContact(ContactsDto dtoContact) {
		Contacts contact = new Contacts();
		BeanUtils.copyProperties(dtoContact, contact);
		contactRepo.save(contact);
	}

}
