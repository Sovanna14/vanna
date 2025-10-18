package com.setec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.setec.entities.Books;

@Controller
public class MyController {  
  @GetMapping({"/","/home"})
  public String home() {
    return "index";
  }
  
  @GetMapping("/about")
  public String about() {
    return "about";
  }
  
  @GetMapping("/service")
  public String service() {
    return "service";
  }
  
  @GetMapping("/menu")
  public String menu() {
    return "menu";
  }
  
  @GetMapping("/contact")
  public String contect() {
    return "contact";
  }
  
  @GetMapping("/reservation")
  public String reservation(Model mod) {
	  Books booked = new Books(
			  1,"Yi Pichsovanna",
			  "0987654322",
			  "sovannayi14@gmail.com",
			  "09/12/2025",
			  "11:11",
			  2
			  );
	  
	  mod.addAttribute("booked",booked);
    return "reservation";
  }
  
  @GetMapping("/testimonial")
  public String testimonial() {
    return "testimonial";
  }
  @GetMapping("/success")
  public String success() {
	  return "success";
  }
}

