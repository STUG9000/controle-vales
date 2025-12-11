package com.example.valeclientes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.valeclientes.model.Client;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ClientController {

    private List<Client> clientes = new ArrayList<>();

    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clientes);
        return "clientes";
    }

    @PostMapping("/clientes/adicionar")
    public String adicionarCliente(@RequestParam String nome) {
        clientes.add(new Client(nome));
        return "redirect:/clientes";
    }

    @PostMapping("/clientes/excluir")
    public String excluirCliente(@RequestParam String nome) {
        clientes.removeIf(c -> c.getNome().equals(nome));
        return "redirect:/clientes";
    }

    @PostMapping("/clientes/usouVale")
    public String usarVale(@RequestParam String nome) {
        clientes.stream()
                .filter(c -> c.getNome().equals(nome))
                .findFirst()
                .ifPresent(Client::usarVale);
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/buscar")
    public String buscarCliente(@RequestParam String query, Model model) {
        List<Client> resultado = clientes.stream()
                .filter(c -> c.getNome().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        model.addAttribute("clientes", resultado);
        return "clientes";
    }
}
