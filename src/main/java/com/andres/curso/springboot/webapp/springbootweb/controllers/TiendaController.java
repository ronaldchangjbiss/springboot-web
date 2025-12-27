package com.andres.curso.springboot.webapp.springbootweb.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.andres.curso.springboot.webapp.springbootweb.models.Producto;

@RestController
public class TiendaController {

    @GetMapping("/tienda")
    public Producto tienda() {

        return new Producto("Laptop", 1000L);
    }
}
