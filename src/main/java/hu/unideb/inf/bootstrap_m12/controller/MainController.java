package hu.unideb.inf.bootstrap_m12.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @GetMapping("/")
    public String showHomepage(){
        return "index";
    }
}
