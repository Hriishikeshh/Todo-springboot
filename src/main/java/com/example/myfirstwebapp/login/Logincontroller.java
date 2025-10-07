package com.example.myfirstwebapp.login;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name ")
public class Logincontroller {
	
	private AuthenticationClass auth;
	
	public Logincontroller(AuthenticationClass auth) {
		super();
		this.auth = auth;
	}

	@RequestMapping(value="login",method = RequestMethod.GET)
	public String loginPage() {
		return "Login";
	}
	
	@RequestMapping(value="login",method = RequestMethod.POST)
	public String welcomepage(@RequestParam String name,@RequestParam String password,ModelMap model) {

//		we use modal to display value in jsp file received in here so data in "" is v imp in model.put("","") and must be variable names	
		if(auth.authenticateFunction(name, password)) {
			model.put("name",name);
			//authentication
			//username:hrishi
			//pass:1234
			return "welcome";
		}
		
		model.put("errormessage","invalid credentials!!!");
		return "Login";
	}
}
