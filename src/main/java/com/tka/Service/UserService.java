  package com.tka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.tka.entity.User;
import com.tka.repository.UserRepository;

@Service
public class UserService  {
	
	@Autowired
	 UserRepository repo;

	public void UsereService(User user) {
		
		repo.save(user);
		
	}

	public Object loginuser(String username, String password) {
		
	User user =	repo.findByUsername(username);
	
	if (user!=null) {
		
		 if (user.getPassword().equals(password)) {
		        return user; // correct credentials
		   
		 }
		 else {
		        return "invalid password"; // wrong password
		    }
		
	}else {
		return "invalid username";
	}
	}
	
	public List<User> getallusers(){
		
		return repo.findAll();
	}

	public List<User> deleteuser(int id) {
		
		try {
			
			repo.deleteById(id);
			List<User>alluser =  getallusers();
			return alluser;
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
		
	}

	public Object showuser(int id) {
		
		User byId = repo.getById(id);
		
		  
		return byId;

	}

	

	public void addOrUpdateuser(User user) {

		 repo.save(user);
		
	}
	
}
