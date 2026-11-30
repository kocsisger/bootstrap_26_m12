package hu.unideb.inf.bootstrap_m12.controller;

import hu.unideb.inf.bootstrap_m12.model.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MainController {
    @GetMapping("/")
    public String showHomepage(){
        return "index";
    }

    @Autowired
    PersonRepository personRepository;

    @GetMapping("/persons")
    public String askljklasdfjklasdfjkl(Model model){
        model.addAttribute("personsList", personRepository.findAll());
        return "persons";
    }

    @PostMapping("/persons/delete/{id}")
    public String deletePerson(@PathVariable Long id) {
        if (personRepository.existsById(id)) {
            personRepository.deleteById(id);
        }
        return "redirect:/persons";
    }

}
