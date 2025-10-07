package com.example.myfirstwebapp.Hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
	
//	say "hello"
	@RequestMapping("say-hello")
	@ResponseBody
	public String sayhello() {
		return "Hello! Nigga";
	}
	
	@RequestMapping("sayhello-html")
	@ResponseBody
	public String sayhellohtml() {
		StringBuffer sb=new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>yo nigga</title>");
		sb.append("</head");
		sb.append("<body>Hi! this is my first html rendering.</body>");
		sb.append("</html>");
		return sb.toString();
	}
	
//	JSP:- using sayhello.jsp for html
	
	@RequestMapping("sayhello-jsp")
	public String sayHelloJsp() {
		return "sayHello";
	}
	
	
}
