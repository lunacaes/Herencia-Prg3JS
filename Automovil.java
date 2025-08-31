/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Luna Caes
 */
public class Automovil extends Vehiculos {

    private String marca;
    private String modelo;
    private double precio;

    // Constructor
    public Automovil(String fechaFabricacion, String vinChasis, String vinMotor,
                     String marca, String modelo, double precio) {
        super(fechaFabricacion, vinChasis, vinMotor); 
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }

    // Método para mostrar datos
    public void mostrarDatos() {
        System.out.println("Detalles del Automóvil:");
        System.out.println("Fecha de Fabricación: " + getFechaFabricacion());
        System.out.println("VIN del Chasis: " + getVinChasis());
        System.out.println("VIN del Motor: " + getVinMotor());
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Precio: $" + getPrecio());
    }
        }