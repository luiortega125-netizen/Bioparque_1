/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bioparque;

import java.util.ArrayList;
import java.util.Scanner;


public class GestionarAnimal {

    Scanner lector = new Scanner(System.in);
    ArrayList<Animal> animales = new ArrayList<>();

    public GestionarAnimal() {

        Mamifero leon = new Mamifero(
                "M001",
                "Leon",
                5,
                190,
                "Macho",
                EstadoSalud.SANO,
                EstadoInventario.DISPONIBLE,
                "Sabana",
                "Corto"
        );

        Ave aguila = new Ave(
                "A001",
                "Aguila real",
                7,
                4.5,
                "Hembra",
                EstadoSalud.SANO,
                EstadoInventario.DISPONIBLE,
                "Montana",
                2.2,
                true
        );

        Reptil tortuga = new Reptil(
                "R001",
                "Tortuga",
                10,
                35,
                "Hembra",
                EstadoSalud.SANO,
                EstadoInventario.DISPONIBLE,
                "Zona tropical",
                "Duras"
        );

        animales.add(leon);
        animales.add(aguila);
        animales.add(tortuga);
    }

    public void registrarDesdeConsola() {

        System.out.print("Ingrese el codigo: ");
        String codigo = lector.nextLine();

        System.out.print("Ingrese el nombre: ");
        String nombre = lector.nextLine();

        System.out.print("Ingrese la edad: ");
        int edad = Integer.parseInt(lector.nextLine());

        System.out.print("Ingrese el peso: ");
        double peso = Double.parseDouble(lector.nextLine());

        System.out.print("Ingrese el sexo: ");
        String sexo = lector.nextLine();

        System.out.print("Ingrese el habitat: ");
        String habitat = lector.nextLine();

        System.out.print("Ingrese la categoria (1-Mamifero, 2-Ave, 3-Reptil): ");
        int categoria = Integer.parseInt(lector.nextLine());

        if (categoria == 1) {

            System.out.print("Ingrese el tipo de pelaje: ");
            String tipoPelaje = lector.nextLine();

            Mamifero mamifero = new Mamifero(
                    codigo,
                    nombre,
                    edad,
                    peso,
                    sexo,
                    EstadoSalud.SANO,
                    EstadoInventario.DISPONIBLE,
                    habitat,
                    tipoPelaje
            );

            animales.add(mamifero);

        } else if (categoria == 2) {

            System.out.print("Ingrese la envergadura: ");
            double envergadura = Double.parseDouble(lector.nextLine());

            System.out.print("¿Puede volar? (true/false): ");
            boolean puedeVolar = Boolean.parseBoolean(lector.nextLine());

            Ave ave = new Ave(
                    codigo,
                    nombre,
                    edad,
                    peso,
                    sexo,
                    EstadoSalud.SANO,
                    EstadoInventario.DISPONIBLE,
                    habitat,
                    envergadura,
                    puedeVolar
            );

            animales.add(ave);

        } else if (categoria == 3) {

            System.out.print("Ingrese el tipo de escamas: ");
            String tipoEscamas = lector.nextLine();

            Reptil reptil = new Reptil(
                    codigo,
                    nombre,
                    edad,
                    peso,
                    sexo,
                    EstadoSalud.SANO,
                    EstadoInventario.DISPONIBLE,
                    habitat,
                    tipoEscamas
            );

            animales.add(reptil);

        } else {
            System.out.println("Categoria no valida.");
            return;
        }

        System.out.println("Animal registrado correctamente.");
    }

    public void listar() {

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        System.out.println("\n===== LISTADO DE ANIMALES =====");

        for (Animal animal : animales) {

            if (animal instanceof Mamifero) {
                System.out.println("Categoria: Mamifero");

            } else if (animal instanceof Ave) {
                System.out.println("Categoria: Ave");

            } else if (animal instanceof Reptil) {
                System.out.println("Categoria: Reptil");
            }

            animal.mostrarInformacion();

            System.out.println("------------------------");
        }
    }

    public void buscarDesdeConsola() {

        System.out.print("Ingrese el codigo del animal: ");
        String codigo = lector.nextLine();

        for (Animal animal : animales) {

            if (animal.getCodigo().equalsIgnoreCase(codigo)) {

                System.out.println("\n===== ANIMAL ENCONTRADO =====");

                if (animal instanceof Mamifero) {
                    System.out.println("Categoria: Mamifero");

                } else if (animal instanceof Ave) {
                    System.out.println("Categoria: Ave");

                } else if (animal instanceof Reptil) {
                    System.out.println("Categoria: Reptil");
                }

                animal.mostrarInformacion();
                return;
            }
        }

        System.out.println("No se encontro el animal.");
    }
}