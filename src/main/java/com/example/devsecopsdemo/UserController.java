package com.example.devsecopsdemo;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final JdbcTemplate jdbc;

    public UserController(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @GetMapping("/user")
    public List<Map<String, Object>> getUser(@RequestParam String name) {
        // VULNERABLE : injection SQL (concatenation)
        String sql = "SELECT * FROM users WHERE name = '" + name + "'";
        return jdbc.queryForList(sql);
    }
}
