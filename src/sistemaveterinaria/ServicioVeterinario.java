/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaveterinaria;

/**
 *
 * @author alevp13
 */
public class ServicioVeterinario {
    private String nombre;
    private double costo;

    public ServicioVeterinario(String nombre, double costo) {
        this.nombre = nombre;
        this.costo = costo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCosto() {
        return costo;
    }

    public boolean esValido() {
        return nombre != null && !nombre.isEmpty() && costo > 0;
    }
    
}
