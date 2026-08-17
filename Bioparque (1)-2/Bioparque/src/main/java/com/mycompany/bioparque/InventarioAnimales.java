package com.mycompany.bioparque;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Centraliza el inventario de animales del bioparque: la comprobacion de
 * codigo unico y las operaciones CRUD (Crear, Leer, Actualizar, Retirar).
 *
 * Las excepciones (IllegalArgumentException, IllegalStateException,
 * NumberFormatException) se capturan aqui, en la capa de interaccion con
 * el usuario, y se traducen en mensajes claros. Nunca se silencian.
 */
public class InventarioAnimales {

    private final Scanner lector = new Scanner(System.in);
    private final ArrayList<Animal> animales = new ArrayList<>();

    public InventarioAnimales() {

        Mamifero leon = new Mamifero(
                "M001", "Leon", 5, 190, "Macho",
                EstadoSalud.SANO, EstadoInventario.DISPONIBLE, "Sabana", "Corto"
        );

        Ave aguila = new Ave(
                "A001", "Aguila real", 7, 4.5, "Hembra",
                EstadoSalud.SANO, EstadoInventario.DISPONIBLE, "Montana", 2.2, true
        );

        Reptil tortuga = new Reptil(
                "R001", "Tortuga", 10, 35, "Hembra",
                EstadoSalud.SANO, EstadoInventario.DISPONIBLE, "Zona tropical", "Duras"
        );

        animales.add(leon);
        animales.add(aguila);
        animales.add(tortuga);
    }

    // ================= Comprobacion centralizada de codigo unico =================

    private boolean existeCodigo(String codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    /**
     * Busca un animal por codigo. Metodo centralizado usado tanto por la
     * consulta directa como por las operaciones de actualizacion y retiro.
     */
    public Animal buscarPorCodigo(String codigo) {
        for (Animal animal : animales) {
            if (animal.getCodigo().equalsIgnoreCase(codigo)) {
                return animal;
            }
        }
        return null;
    }

    // ================= CREATE =================

    public void registrarDesdeConsola() {
        try {
            System.out.print("Ingrese el codigo: ");
            String codigo = lector.nextLine().trim();

            if (codigo.isEmpty()) {
                throw new IllegalArgumentException("El codigo no puede estar vacio.");
            }
            if (existeCodigo(codigo)) {
                throw new IllegalArgumentException("Ya existe un animal registrado con el codigo '" + codigo + "'.");
            }

            System.out.print("Ingrese el nombre: ");
            String nombre = lector.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = Integer.parseInt(lector.nextLine().trim());

            System.out.print("Ingrese el peso: ");
            double peso = Double.parseDouble(lector.nextLine().trim());

            System.out.print("Ingrese el sexo: ");
            String sexo = lector.nextLine();

            System.out.print("Ingrese el habitat: ");
            String habitat = lector.nextLine();

            System.out.print("Ingrese la categoria (1-Mamifero, 2-Ave, 3-Reptil): ");
            int categoria = Integer.parseInt(lector.nextLine().trim());

            Animal nuevoAnimal;

            switch (categoria) {
                case 1: {
                    System.out.print("Ingrese el tipo de pelaje: ");
                    String tipoPelaje = lector.nextLine();

                    nuevoAnimal = new Mamifero(codigo, nombre, edad, peso, sexo,
                            EstadoSalud.SANO, EstadoInventario.DISPONIBLE, habitat, tipoPelaje);
                    break;
                }
                case 2: {
                    System.out.print("Ingrese la envergadura: ");
                    double envergadura = Double.parseDouble(lector.nextLine().trim());

                    System.out.print("¿Puede volar? (true/false): ");
                    boolean puedeVolar = Boolean.parseBoolean(lector.nextLine().trim());

                    nuevoAnimal = new Ave(codigo, nombre, edad, peso, sexo,
                            EstadoSalud.SANO, EstadoInventario.DISPONIBLE, habitat, envergadura, puedeVolar);
                    break;
                }
                case 3: {
                    System.out.print("Ingrese el tipo de escamas: ");
                    String tipoEscamas = lector.nextLine();

                    nuevoAnimal = new Reptil(codigo, nombre, edad, peso, sexo,
                            EstadoSalud.SANO, EstadoInventario.DISPONIBLE, habitat, tipoEscamas);
                    break;
                }
                default:
                    System.out.println("Categoria no valida. No se registro el animal.");
                    return;
            }

            animales.add(nuevoAnimal);
            System.out.println("Animal registrado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: ingreso un valor numerico invalido. Verifique edad, peso u otros campos numericos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= READ =================

    public void listar() {

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        System.out.println("\n===== LISTADO DE ANIMALES =====");

        for (Animal animal : animales) {
            imprimirCategoria(animal);
            animal.mostrarInformacion();
            System.out.println("------------------------");
        }
    }

    public void buscarDesdeConsola() {
        System.out.print("Ingrese el codigo del animal: ");
        String codigo = lector.nextLine().trim();

        Animal animal = buscarPorCodigo(codigo);

        if (animal == null) {
            System.out.println("No se encontro el animal.");
            return;
        }

        System.out.println("\n===== ANIMAL ENCONTRADO =====");
        imprimirCategoria(animal);
        animal.mostrarInformacion();
    }

    private void imprimirCategoria(Animal animal) {
        if (animal instanceof Mamifero) {
            System.out.println("Categoria: Mamifero");
        } else if (animal instanceof Ave) {
            System.out.println("Categoria: Ave");
        } else if (animal instanceof Reptil) {
            System.out.println("Categoria: Reptil");
        }
    }

    // ================= UPDATE =================

    public void actualizarDesdeConsola() {
        System.out.print("Ingrese el codigo del animal a actualizar: ");
        String codigo = lector.nextLine().trim();

        Animal animal = buscarPorCodigo(codigo);

        if (animal == null) {
            System.out.println("No se encontro el animal.");
            return;
        }

        System.out.println("\n----- Actualizar animal " + animal.getCodigo() + " -----");
        System.out.println("1. Actualizar peso");
        System.out.println("2. Trasladar de habitat");
        System.out.println("3. Poner en observacion");
        System.out.println("4. Activar (volver a DISPONIBLE)");
        System.out.println("0. Cancelar");
        System.out.print("Seleccione una opcion: ");

        try {
            int opcion = Integer.parseInt(lector.nextLine().trim());

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nuevo peso: ");
                    double nuevoPeso = Double.parseDouble(lector.nextLine().trim());
                    animal.actualizarPeso(nuevoPeso);
                    System.out.println("Peso actualizado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el nuevo habitat: ");
                    String nuevoHabitat = lector.nextLine();
                    animal.trasladarHabitat(nuevoHabitat);
                    System.out.println("Habitat actualizado correctamente.");
                    break;

                case 3:
                    animal.ponerEnObservacion();
                    System.out.println("El animal quedo en observacion.");
                    break;

                case 4:
                    animal.activar();
                    System.out.println("El animal quedo disponible.");
                    break;

                case 0:
                    System.out.println("Actualizacion cancelada.");
                    break;

                default:
                    System.out.println("Opcion fuera de rango.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: ingreso un valor numerico invalido.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE (logico) =================

    /**
     * Retira un animal del inventario activo. No lo elimina fisicamente
     * del ArrayList: solo cambia su estado a RETIRADO, conservando su
     * informacion e historial (ver Decision obligatoria).
     */
    public void retirarDesdeConsola() {
        System.out.print("Ingrese el codigo del animal a retirar: ");
        String codigo = lector.nextLine().trim();

        Animal animal = buscarPorCodigo(codigo);

        if (animal == null) {
            System.out.println("No se encontro el animal.");
            return;
        }

        try {
            animal.retirar();
            System.out.println("El animal " + animal.getCodigo() + " fue retirado correctamente.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
