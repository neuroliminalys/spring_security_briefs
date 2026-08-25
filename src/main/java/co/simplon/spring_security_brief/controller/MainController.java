package co.simplon.spring_security_brief.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class MainController {
    @GetMapping("/")
    public String getHome() {
        return "Hello World!";
    }

    @GetMapping("/profile")
    public String getProfile() {
        return "Here is my account information";
    }
    
    @GetMapping("/admin")
    public String getAdminDashboard() {
        return "Admin dashboard";
    }
    
    
}
