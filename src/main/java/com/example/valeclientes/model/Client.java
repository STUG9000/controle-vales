package com.example.valeclientes.model;

import java.time.LocalDate;

public class Client {
    private String nome;
    private LocalDate ultimoVale;

    public Client(String nome) {
        this.nome = nome;
        this.ultimoVale = null;
    }

    public String getNome() {
        return nome;
    }

    public boolean usouValeEsteMes() {
        if (ultimoVale == null) return false;
        return ultimoVale.getMonth() == LocalDate.now().getMonth() &&
               ultimoVale.getYear() == LocalDate.now().getYear();
    }

    public void usarVale() {
        this.ultimoVale = LocalDate.now();
    }
}
