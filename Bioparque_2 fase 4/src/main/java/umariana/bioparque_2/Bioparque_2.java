/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package umariana.bioparque_2;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Bioparque_2 {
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
            System.out.println("6. Filtrar animales por estado (resumen basico)");
            System.out.println("7. Ejecutar comportamiento de todos los animales");
            System.out.println("8. Resumen total y conteo por categoria");
            System.out.println("0. Salir");
            System.out.println("============================");
            System.out.print("Seleccione una opcion: ");

            String entrada = lector.nextLine().trim();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero de opcion valido.");
                opcion = -1; 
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

                case 6:
                    inventario.filtrarDesdeConsola();
                    break;

                case 7:
                    inventario.ejecutarComportamientoDeTodos();
                    break;

                case 8:
                    inventario.resumenTotalDesdeConsola();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                case -1:
                    break;

                default:
                    System.out.println("Opcion fuera de rango. Intente de nuevo.");
            }

        } while (opcion != 0);

    }
}
