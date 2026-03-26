package com.example.springboot_simple;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@RequestMapping("/test")
	public String test() {
		return "Hello student";
	}
	@RequestMapping("/contact")
	public String contact() {
		return "Contact us at: 722399945";

}
}