package com.example.helloworld.service;

import com.example.helloworld.model.Greeting;
import com.example.helloworld.util.StringHelper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GreetingService {

    private final AtomicLong counter = new AtomicLong();
    private final List<Greeting> history = new ArrayList<>();

    public Greeting createGreeting(String name) {
        String capitalized = StringHelper.capitalize(name);
        String message = "Hello, " + capitalized + "!";
        Greeting greeting = new Greeting(counter.incrementAndGet(), capitalized, message);
        history.add(greeting);
        return greeting;
    }

    public List<Greeting> getHistory() {
        return List.copyOf(history);
    }

    public Greeting findById(long id) {
        return history.stream()
                .filter(g -> g.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public String getStats() {
        int total = history.size();
        int totalVowels = history.stream()
                .mapToInt(g -> StringHelper.countVowels(g.getName()))
                .sum();
        return String.format("Total greetings: %d, Total vowels in names: %d", total, totalVowels);
    }
}
