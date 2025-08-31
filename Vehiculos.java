/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Luna Caes
 */
public class Vehiculos {

    private String fechaFabricacion;
    private String vinChasis;
    private String vinMotor;

    public Vehiculos(String fechaFabricacion, String vinChasis, String vinMotor) {
        this.fechaFabricacion = fechaFabricacion;
        this.vinChasis = vinChasis;
        this.vinMotor = vinMotor;
    }

    public String getFechaFabricacion() {
        return fechaFabricacion;
    }

    public void setFechaFabricacion(String fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }

    public String getVinChasis() {
        return vinChasis;
    }

    public void setVinChasis(String vinChasis) {
        this.vinChasis = vinChasis;
    }

    public String getVinMotor() {
        return vinMotor;
    }

    public void setVinMotor(String vinMotor) {
        this.vinMotor = vinMotor;
    }
    
}
