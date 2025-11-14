package com.Spring_Boot_Project.Spring_Demo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  // This method handles GET requests to "/hello" and returns the message
  @GetMapping("/hello")
  public String sayHello() {
    return "Hii from Sarabjeet";
  }
}