package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  record Hello(String message) {}

  @GetMapping("/hello")
  public Hello hello() {
    return new Hello("Hello, World!");
  }
}
