package com.example;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
private final AtomicLong counter = new AtomicLong();
    @GetMapping("/")
    public String hello() {
        return "Hello World! My Spring Boot application is working.";
    }

    @GetMapping("/about")
    public String about() {
        return "This is my first Spring Boot application.";
    }

    @GetMapping("/student")
    public String student() {
        return "Student page";
    }
@GetMapping("/greet")
public String greet(@RequestParam(defaultValue = "DINA") String name) {
    return "Hello " + name + "!";
}
@GetMapping("/student-info")
public Student studentInfo() {
    return new Student(202436020331L, "DINA", "Computer Sciences");
}
@GetMapping("/welcome")
public String welcome() {
    return "Welcome, DINA! Your Spring Boot application is running.";
}
@GetMapping("/greeting")
public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
    return new Greeting(counter.incrementAndGet(), "Hello, " + name + "!");
}
}