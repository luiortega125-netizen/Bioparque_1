/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bioparque;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Bioparque {

    public static void main(String[] args) {
        GestionarAnimal inventario = new GestionarAnimal();
        Scanner lector = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n===== MENU DE OPCIONES =====");
            System.out.println("1. Registrar animal");
            System.out.println("2. Listar animales");
            System.out.println("3. Buscar animal");
            System.out.println("0. Salir");
            System.out.println("============================");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(lector.nextLine());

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

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion fuera de rango. Intente de nuevo.");
            }

        } while (opcion != 0);

    }
}
