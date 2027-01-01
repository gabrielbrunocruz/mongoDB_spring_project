package com.nelioalves.wokshopmongo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nelioalves.wokshopmongo.domain.User;
import com.nelioalves.wokshopmongo.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repo;

	public List<User> findall() {
		return repo.findAll();

	}
}
