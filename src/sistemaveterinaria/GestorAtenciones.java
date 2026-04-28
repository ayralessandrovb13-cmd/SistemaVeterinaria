/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaveterinaria;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author alevp13
 */
public class GestorAtenciones {
    private List<Atencion> atenciones;
    private int contadorId;

    public GestorAtenciones() {
        atenciones = new ArrayList<>();
        contadorId = 1;
    }

    // Crear nueva atención
    public Atencion crearAtencion() {
        Atencion nueva = new Atencion(contadorId++);
        atenciones.add(nueva);
        return nueva;
    }

    // Buscar atención por ID
    public Atencion buscarAtencion(int id) {
        for (Atencion a : atenciones) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    // Listar todas las atenciones
    public void listarAtenciones() {
        if (atenciones.isEmpty()) {
            System.out.println("⚠ No hay atenciones registradas");
            return;
        }

        for (Atencion a : atenciones) {
            System.out.println(a.getResumen());
            System.out.println("------------------------");
        }
    }
}
