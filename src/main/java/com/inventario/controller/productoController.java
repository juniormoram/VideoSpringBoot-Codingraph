/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.inventario.controller;

import com.inventario.model.producto;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Junior
 */

@RestController
@RequestMapping("/api/productos")
public class productoController {
    
    private List<producto> productos = new ArrayList<>();
    
    // Constructor - Datos Iniciales
    public productoController(){
        productos.add(new producto(1,"Arroz",1400, 35));
        productos.add(new producto(2,"Azucar",1200, 15));
        productos.add(new producto(3,"Frijoles",1000, 25));
    }
    
    // Get: Obtener los productos
    @GetMapping
    public List<producto> listasProductos(){
        return productos;
    }
    
    // Get: Obtener producto por id
    @GetMapping("/{id}")
    public producto obtenerPorId(@PathVariable int id){
        return productos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
