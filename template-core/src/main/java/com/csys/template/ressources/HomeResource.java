package com.csys.template.ressources;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeResource {

    @GetMapping("/")
    public String redirectToApiDocumentation() {
        return "redirect:/index.html";
    }
}
