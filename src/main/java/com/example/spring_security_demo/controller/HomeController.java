package com.example.spring_security_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {


@GetMapping("/")
public String home() {
return "Bienvenue sur l'application sécurisée";
}


@GetMapping("/public")
public String publicPage() {
return "Page publique accessible sans authentification";
}


@GetMapping("/admin")
public String adminPage() {
return "Page ADMIN - accès réservé";
}

@GetMapping("/xyz")
public String xyzPage() {
return "Page xyz ";
}
}
