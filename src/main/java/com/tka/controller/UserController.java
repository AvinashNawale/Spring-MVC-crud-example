package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.tka.Service.UserService;
import com.tka.entity.User;

@Controller
public class UserController {
	
	@Autowired
	UserService service;
	
	@RequestMapping(value= "/" , method = RequestMethod.POST)
	public String OpenLoginPage() {
		
		return "login";
		
	}
		
	@RequestMapping( "/login")
	public String loginuser(@RequestParam String Username , @RequestParam String Password) {
		
		
		System.out.println(Username);
		System.out.println(Password);
		
		return "login" ;
		
		
	}
	
	  @GetMapping("/login") public String loginuser() {
	  
	  return "login" ;
	  
	  }
	
	@RequestMapping("/register")
	public String openRegisterPage() {
	    return "register"; 
	}
	
	  @GetMapping("/register-user")
	  public String openRegisterForm() { return
	  "register"; }
	 
	  
	  
	  @PostMapping("login")
	  public String loginuser(@ModelAttribute User user , Model model) {
		  
		 Object object =  service.loginuser(user.getUsername(),user.getPassword());
		 
		 if (object instanceof User) {
			 
			 List<User> allusers = service.getallusers();
			 
			 model.addAttribute("users", allusers);
			 return "home";
			 
		 }else {
			 model.addAttribute("message", object);
			 return "login";
		 }
		  
	  }
	  
	  @PostMapping("/register-user") 
	  public String RegisterUser(@ModelAttribute User user, Model model) {
	  
		service.UsereService(user);  
		
		String msg = "User Added Successfully....!!";
		
		/* model.addAttribute("msg", msg); */
	  
		model.addAttribute("message", msg);
		
	  return "login" ;
	  
	  
	  }
	  
	  @GetMapping("/delete-user/{id}") 
	  public String DeleteUser(@PathVariable int id, Model model) {
	  
		service.deleteuser(id);  
		
		String msg = "User Deleted Successfully....!!";
	
		List<User>allusers = service.getallusers();  
		model.addAttribute("users", allusers);
		model.addAttribute("message", msg);
		
	  return "home" ;
	  
	  
	  }
	  
	  @GetMapping("/show-user/{id}") 
	  public String ShowUser(@PathVariable int id, Model model) {
	
		  Object showuser = service.showuser(id);
		  
		  model.addAttribute("user",showuser);
		  
		  return "profile";
	  }

	  @PostMapping("/update-user") 
	  public String UpdateUser(@ModelAttribute User user, Model model) {
	  
		service.addOrUpdateuser(user);  
		
		String msg = "User Updated Successfully....!!";
		
		List<User> getallusers = service.getallusers();
	   
		model.addAttribute("users", getallusers);
		
	  return "home" ;
	  
	  
	  }
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
}
