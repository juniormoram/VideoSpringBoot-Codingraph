/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.inventario.model;

/**
 *
 * @author Junior
 */
public class producto {
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    
    // Constructor de clase producto
    public producto(int id, String nombre, double precio, int cantidad){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    // Métodos - Getters
    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public double getPrecio() {return precio;}
    public int getCantidad() {return cantidad;}  
    
    
}
