package com.jobsearch.autojobsearch.Controller;

import com.jobsearch.autojobsearch.services.EmailService;
import com.jobsearch.autojobsearch.services.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class UserController {
    @Autowired
    private EmailService emailService;
    @Autowired
    private GeminiService geminiService;

    @GetMapping("/test")
    public String getUserName(){
        return "Welcome User";
    }


    @GetMapping("/sendMail")
    public String sendMail() {
        System.out.println("Entered in the send mail method ");
        emailService.sendSimpleEmail(
                "kadiriyesepu18@gmail.com",
                "Spring Boot Mail Test",
                "Hello, this is a test email from Spring Boot!"
        );
        return "Mail Sent Successfully!";
    }
    @GetMapping("/gemini/ask")
    public Mono<String> askGemini() {
        return geminiService.askGemini("can you check any SRE2 roles are available or not the url  https://careers.smartrecruiters.com/Entain/entain-india");
    }
}
