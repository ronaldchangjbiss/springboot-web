package com.andres.curso.springboot.webapp.springbootweb.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private Long precio;

    public Producto(String nombre, Long precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

}
