package com.example.valeclientes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class LoginController {

    @GetMapping("/")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String usuario,
                        @RequestParam String senha,
                        Model model) {
        if ("admin".equals(usuario) && "1234".equals(senha)) {
            return "redirect:/clientes";
        } else {
            model.addAttribute("erro", "Usuário ou senha incorretos!");
            return "login";
        }
    }
}
