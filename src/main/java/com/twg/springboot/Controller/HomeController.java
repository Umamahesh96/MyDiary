package com.twg.springboot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.twg.springboot.Entity.User;
import com.twg.springboot.Service.EntryService;
import com.twg.springboot.Service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@Autowired
	private UserService userService;
	@Autowired
	HttpSession session;
	
	@GetMapping("/")
	public String homePage(Model model){
		return "index";
	}
	
	@PostMapping(value = "saveuser")
	public String saveuser(@ModelAttribute("user") User user) {
		//code to save user details in the DB
		String model = new String("register success");
		return model;
	}
	
	@Autowired
	private EntryService entryService;
	
}
