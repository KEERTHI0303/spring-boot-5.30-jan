package com.example.moni;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {
	@GetMapping("/op")
	String show() {
		System.out.println("developer");
		return "<h1>hello hi</h1>";
	}
	@GetMapping("/sh")
	String data() {
		System.out.println("details");
		entity ob=new entity();
		ob.setAge(90);
		ob.setId(89);
		ob.setName("abc");
		return "<h1>"+(ob.getAge()+"  "+
		ob.getId()+ob.getName())+"</h1>";
	}
}
