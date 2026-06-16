package com.firstrestfulapp.restfulapp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.firstrestfulapp.restfulapp.entity.User;


@Repository
public interface UserRepository extends CrudRepository<User,String>{

}
