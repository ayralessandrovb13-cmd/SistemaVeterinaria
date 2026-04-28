/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaveterinaria;

/**
 *
 * @author alevp13
 */
public class DetalleAtencion {
    private ServicioVeterinario servicio;
    private double costoEnElMomento;

    public DetalleAtencion(ServicioVeterinario servicio) {
        this.servicio = servicio;
        this.costoEnElMomento = servicio.getCosto();
    }

    public double getCosto() {
        return costoEnElMomento;
    }

    public String getNombreServicio() {
        return servicio.getNombre();
    }
    
}
