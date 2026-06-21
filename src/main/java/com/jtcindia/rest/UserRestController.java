package com.jtcindia.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jtcindia.binding.DashboardCard;
import com.jtcindia.binding.LoginForm;
import com.jtcindia.service.UserService;

@RestController
public class UserRestController {

	@Autowired
	private UserService userService;

	@PostMapping("/login")
	public String login(LoginForm loginForm) {
		String status = userService.login(loginForm);
		if (status.equals("success")) {
			return "redirect:/dashboard";
		} else {
			return status;
		}

	}
	
	
	@GetMapping("/dashboard")
	public ResponseEntity<DashboardCard>   buildDashboard(){
		
		DashboardCard dashboardCard = userService.fetchDashboardInfo();
		
		return new ResponseEntity<>(dashboardCard,HttpStatus.OK);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
