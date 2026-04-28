/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaveterinaria;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author alevp13
 */
public class Atencion {
    private int id;
    private LocalDateTime fechaHora;
    private List<DetalleAtencion> detalles;

    public Atencion(int id) {
        this.id = id;
        this.fechaHora = LocalDateTime.now();
        this.detalles = new ArrayList<>();
    }

    public boolean agregarServicio(ServicioVeterinario servicio) {
        if (servicio == null || !servicio.esValido()) {
            return false;
        }
        detalles.add(new DetalleAtencion(servicio));
        return true;
    }

    public double calcularTotal() {
        if (detalles.isEmpty()) {
            throw new IllegalStateException("No hay servicios en la atención");
        }

        double total = 0;
        for (DetalleAtencion d : detalles) {
            total += d.getCosto();
        }
        return total;
    }

    public String getResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Atención ID: ").append(id).append("\n");
        sb.append("Fecha: ").append(fechaHora).append("\n");

        for (DetalleAtencion d : detalles) {
            sb.append("- ").append(d.getNombreServicio())
              .append(" S/ ").append(d.getCosto()).append("\n");
        }

        if (!detalles.isEmpty()) {
            sb.append("Total: S/ ").append(calcularTotal()).append("\n");
        } else {
            sb.append("Sin servicios\n");
        }

        return sb.toString();
    }

    public int getCantidadServicios() {
        return detalles.size();
    }

    public int getId() {
        return id;
    }
    
}
