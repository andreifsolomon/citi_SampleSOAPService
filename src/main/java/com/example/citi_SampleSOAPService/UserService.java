package com.example.citi_SampleSOAPService;

import com.example.citi_SampleSOAPService.user.User;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private static final Map<String, User> users = new HashMap<>();

    @PostConstruct
    public void initialize() {
        User john = new User();
        john.setName("John");
        john.setEmail("john@example.com");
        users.put(john.getName(), john);

        User peter = new User();
        peter.setName("Peter");
        peter.setEmail("peter@example.com");
        users.put(peter.getName(), peter);
    }

    public User getUser(String name) {
        return users.get(name);
    }
}
