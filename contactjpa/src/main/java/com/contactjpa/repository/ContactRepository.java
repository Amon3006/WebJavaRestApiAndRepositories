package com.contactjpa.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.contactjpa.contactjpa.entity.Contacts;


@Repository
public interface ContactRepository extends CrudRepository<Contacts, Integer> {

}
