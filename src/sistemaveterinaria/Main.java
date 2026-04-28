/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaveterinaria;

import java.util.Scanner;
/**
 *
 * @author alevp13
 */
public class Main {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorAtenciones gestor = new GestorAtenciones();

        int opcion;

        do {
            System.out.println("\n=== SISTEMA VETERINARIA ===");
            System.out.println("1. Crear atención");
            System.out.println("2. Agregar servicio a atención");
            System.out.println("3. Listar atenciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    gestor.crearAtencion();
                    System.out.println("✅ Atención creada correctamente");
                    break;

                case 2:
                    System.out.print("Ingrese ID de la atención: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Atencion at = gestor.buscarAtencion(id);

                    if (at == null) {
                        System.out.println("❌ Atención no encontrada");
                        break;
                    }

                    System.out.print("Nombre del servicio: ");
                    String nombre = sc.nextLine();

                    System.out.print("Costo del servicio: ");
                    double costo = sc.nextDouble();

                    try {
                        ServicioVeterinario s = new ServicioVeterinario(nombre, costo);

                        if (at.agregarServicio(s)) {
                            System.out.println("✅ Servicio agregado");
                        } else {
                            System.out.println("❌ Datos inválidos");
                        }

                    } catch (Exception e) {
                        System.out.println("❌ Error: " + e.getMessage());
                    }

                    break;

                case 3:
                    gestor.listarAtenciones();
                    break;

                case 0:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }
}
