package com.idat.pe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    @GetMapping("/cursos")
    public String cursos() {
        return "cursos-list";
    }
    
    @GetMapping("/temas")
    public String temas() {
        return "temas-list";
    }
}