package com.springboot.taskify.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.bind.annotation.RestController;

@Controller
@CrossOrigin(origins = "http://localhost:5173")
public class SayHelloController {
	//"say-hello" => "Hello!"
	
	// http://localhost:8080/say-hello
	@RequestMapping("say-hello")
	@ResponseBody
	public String sayHello() {
		return "Hello";
	}
	
	@RequestMapping("say-hello-html")
	@ResponseBody
	public String sayHelloHtml() {
		
		StringBuffer sb=new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>My First HTML Page</title>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("<h1>Hello This is HTML Page</h1>");
		sb.append("</body>");
		sb.append("</html>");
		
		return sb.toString();
	}
	
	// Using JSP
	//"say-hello-jsp"=> sayHello.jsp
	// src/ main/ resources/ META-INF/ resources/ WEB-INF/ jsp/ sayHello.jsp
	@RequestMapping("say-hello-jsp")
//	@ResponseBody
	public String sayHelloJsp() {
		return "sayHello";
	}
	
}
