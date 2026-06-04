package com.example.blog_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class BlogAppController {
    @GetMapping("/")
    public String blog() {
        return "home";
    }
    
    @GetMapping("/postedForm")
    public String form() {
        return "postedForm";
    }
    
    @PostMapping("/postedForm")
    public String form(@ModelAttribute Form form,Model Model) {

        model.ModelAttribute("",);
        return ;
    }
    
}