package com.example.myfirstwebapp.login;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationClass {
	public boolean authenticateFunction(String username,String password) {
		boolean validusername=username.equalsIgnoreCase("hrishi");
		boolean validpassword=password.equalsIgnoreCase("1234");
		return validpassword && validusername;
	}
}
