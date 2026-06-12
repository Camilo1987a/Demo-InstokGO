package com.example.demo.entity;

import jakarta.persistence.*;

/**
 * ENTIDAD QUE REPRESENTA LOS PRODUCTOS DEL SISTEMA.
 */

@Entity
@Table(name = "productos")
public class Producto {

    /**
     * IDENTIFICADOR ÚNICO DEL PRODUCTO
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * NOMBRE DEL PRODUCTO
     */
    private String nombre;

    /**
     * PRECIO DEL PRODUCTO
     */
    private Double precio;

    public Producto() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}