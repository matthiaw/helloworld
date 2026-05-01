package com.example.helloworld.controller;

import com.example.helloworld.model.Greeting;
import com.example.helloworld.service.GreetingService;
import com.example.helloworld.util.StringHelper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/")
    public String index() {
        return "Hello World!";
    }

    @GetMapping("/greet")
    public Greeting greet(@RequestParam(defaultValue = "World") String name) {
        return greetingService.createGreeting(name);
    }

    @GetMapping("/greet/{id}")
    public Greeting getGreeting(@PathVariable long id) {
        return greetingService.findById(id);
    }

    @GetMapping("/history")
    public List<Greeting> history() {
        return greetingService.getHistory();
    }

    @GetMapping("/stats")
    public String stats() {
        return greetingService.getStats();
    }

    @GetMapping("/reverse")
    public String reverse(@RequestParam String text) {
        return StringHelper.reverse(text);
    }
}
