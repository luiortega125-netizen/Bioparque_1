package com.mycompany.bioparque;

import java.util.Scanner;

/**
 * Clase principal. Muestra el menu y delega toda la logica de negocio en
 * InventarioAnimales. Las entradas invalidas del menu se controlan aqui
 * mismo con mensajes claros, sin silenciar errores.
 */
public class Bioparque {

    public static void main(String[] args) {
        InventarioAnimales inventario = new InventarioAnimales();
        Scanner lector = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n===== MENU DE OPCIONES =====");
            System.out.println("1. Registrar animal");
            System.out.println("2. Listar animales");
            System.out.println("3. Buscar animal");
            System.out.println("4. Actualizar animal (peso, habitat, observacion, activar)");
            System.out.println("5. Retirar animal");
            System.out.println("0. Salir");
            System.out.println("============================");
            System.out.print("Seleccione una opcion: ");

            String entrada = lector.nextLine().trim();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero de opcion valido.");
                opcion = -1; // Fuerza a repetir el ciclo sin romper el programa
            }

            switch (opcion) {
                case 1:
                    inventario.registrarDesdeConsola();
                    break;

                case 2:
                    inventario.listar();
                    break;

                case 3:
                    inventario.buscarDesdeConsola();
                    break;

                case 4:
                    inventario.actualizarDesdeConsola();
                    break;

                case 5:
                    inventario.retirarDesdeConsola();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                case -1:
                    // Ya se informo el error de formato arriba.
                    break;

                default:
                    System.out.println("Opcion fuera de rango. Intente de nuevo.");
            }

        } while (opcion != 0);

    }
}
