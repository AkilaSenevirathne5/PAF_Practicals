package com.paf.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // Required to make endpoints accessible over the web
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // ---------------------------------------------------------
    // PRACTICAL 3 - PART 2: Hello World App
    // ---------------------------------------------------------
    @GetMapping("/")
    public String rootEndpoint() {
        return "Hello world!";
    }

    // ---------------------------------------------------------
    // PRACTICAL 3 - PART 3: Self Guided Activity (Query Param)
    // Example: http://localhost:8080/hello?name=Amith
    // ---------------------------------------------------------
    @GetMapping("/hello")
    public String helloEndpoint(@RequestParam(name = "name", defaultValue = "Student") String name) {
        return "Hello " + name;
    }

    // ---------------------------------------------------------
    // EXTENSION SHEET - Task 1: Custom Greeting Endpoint
    // Example: http://localhost:8080/greet
    // ---------------------------------------------------------
    @GetMapping("/greet")
    public String defaultGreet() {
        return "Welcome to Spring Boot!";
    }

    // ---------------------------------------------------------
    // EXTENSION SHEET - Task 2 & 3: Path Variable & Query Parameter
    // Example 1: http://localhost:8080/greet/John
    // Example 2: http://localhost:8080/greet/John?message=Good to see you!
    // ---------------------------------------------------------
    @GetMapping("/greet/{name}")
    public String personalizedGreet(@PathVariable String name, 
                                    @RequestParam(name = "message", required = false) String message) {
        if (message != null) {
            return "Hello " + name + "! " + message;
        } else {
            return "Hello " + name + "! Welcome to Spring Boot!";
        }
    }
}
