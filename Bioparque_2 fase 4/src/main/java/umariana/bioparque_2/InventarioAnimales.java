/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umariana.bioparque_2;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

/**
 *
 * @author ASUS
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

    private boolean existeCodigo(String codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    public Animal buscarPorCodigo(String codigo) {
        for (Animal animal : animales) {
            if (animal.getCodigo().equalsIgnoreCase(codigo)) {
                return animal;
            }
        }
        return null;
    }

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

    public List<Animal> filtrarPorEstado(EstadoInventario estado) {
        List<Animal> resultado = new ArrayList<>();
        for (Animal animal : animales) {
            if (animal.getEstadoInventario() == estado) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    public void filtrarDesdeConsola() {
        System.out.println("\n----- Filtrar animales por estado -----");
        System.out.println("1. DISPONIBLE");
        System.out.println("2. NO_DISPONIBLE");
        System.out.println("3. EN_CUARENTENA");
        System.out.println("4. EN_OBSERVACION");
        System.out.println("5. RETIRADO");
        System.out.print("Seleccione una opcion: ");

        try {
            int opcion = Integer.parseInt(lector.nextLine().trim());
            EstadoInventario estado;

            switch (opcion) {
                case 1: estado = EstadoInventario.DISPONIBLE; break;
                case 2: estado = EstadoInventario.NO_DISPONIBLE; break;
                case 3: estado = EstadoInventario.EN_CUARENTENA; break;
                case 4: estado = EstadoInventario.EN_OBSERVACION; break;
                case 5: estado = EstadoInventario.RETIRADO; break;
                default:
                    System.out.println("Opcion fuera de rango.");
                    return;
            }

            List<Animal> filtrados = filtrarPorEstado(estado);

            if (filtrados.isEmpty()) {
                System.out.println("No hay animales en estado " + estado + ".");
                return;
            }

            System.out.println("\n===== ANIMALES EN ESTADO " + estado + " =====");
            for (Animal animal : filtrados) {
                imprimirCategoria(animal);
                System.out.println(animal.resumenBasico());
                System.out.println("------------------------");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un numero de opcion valido.");
        }
    }
    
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

    public void ejecutarComportamientoDeTodos() {

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados para ejecutar su comportamiento.");
            return;
        }

        System.out.println("\n===== COMPORTAMIENTO DE CADA ANIMAL (despacho polimorfico) =====");

        for (Animal animal : animales) {
            imprimirCategoria(animal);
            System.out.println("Nombre: " + animal.getNombre());
            System.out.println("  Sonido      -> " + animal.emitirSonido());
            System.out.println("  Alimentacion-> " + animal.obtenerTipoAlimentacion());
            System.out.println("  Cuidados    -> " + animal.describirCuidados());
            System.out.println("------------------------");
        }
    }
    
    public void resumenTotalDesdeConsola() {

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        int totalMamiferos = 0;
        int totalAves = 0;
        int totalReptiles = 0;
        int totalActivos = 0;
        int totalRetirados = 0;
        double pesoTotal = 0.0;
        double racionTotal = 0.0;

        for (Animal animal : animales) {

            if (animal instanceof Mamifero) {
                totalMamiferos++;
            } else if (animal instanceof Ave) {
                totalAves++;
            } else if (animal instanceof Reptil) {
                totalReptiles++;
            }

            pesoTotal += animal.getPeso();
            racionTotal += animal.calcularRacionDiaria();

            if (animal.getEstadoInventario() == EstadoInventario.RETIRADO) {
                totalRetirados++;
            } else {
                totalActivos++;
            }
        }

        System.out.println("\n===== RESUMEN TOTAL DEL INVENTARIO =====");
        System.out.println("Total de animales registrados: " + animales.size());
        System.out.println("  Activos (no retirados): " + totalActivos);
        System.out.println("  Retirados: " + totalRetirados);

        System.out.println("Conteo por categoria:");
        System.out.println("  Mamifero: " + totalMamiferos);
        System.out.println("  Ave: " + totalAves);
        System.out.println("  Reptil: " + totalReptiles);

        System.out.printf("Peso total del inventario: %.2f kg%n", pesoTotal);
        System.out.printf("Racion diaria total estimada: %.2f kg%n", racionTotal);
    }
}