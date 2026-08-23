/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umariana.bioparque_2;

/**
 *
 * @author ASUS
 */
public abstract class Animal implements Alimentable {
    
    private final String codigo;        
    private String nombre;
    private int edad;
    private double peso;
    private String sexo;
    private EstadoSalud estadoSalud;
    private EstadoInventario estadoInventario;
    private String habitat;

    public Animal(String codigo, String nombre, int edad, double peso,
                  String sexo, EstadoSalud estadoSalud,
                  EstadoInventario estadoInventario, String habitat) {

        validarTexto(codigo, "El codigo");
        validarTexto(nombre, "El nombre");
        validarEdad(edad);
        validarPeso(peso);
        validarTexto(sexo, "El sexo");
        validarTexto(habitat, "El habitat");

        if (estadoSalud == null) {
            throw new IllegalArgumentException("El estado de salud es obligatorio.");
        }
        if (estadoInventario == null) {
            throw new IllegalArgumentException("El estado de inventario es obligatorio.");
        }

        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.sexo = sexo;
        this.estadoSalud = estadoSalud;
        this.estadoInventario = estadoInventario;
        this.habitat = habitat;
    }
    protected static void validarTexto(String valor, String etiqueta) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(etiqueta + " es obligatorio y no puede estar vacio.");
        }
    }

    protected static void validarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
    }

    protected static void validarPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
    }
    public abstract String emitirSonido(); 
    public abstract String obtenerTipoAlimentacion();
    public abstract String describirCuidados();
    
    public String resumenBasico() {
        return String.format(
                "%s (%s) | Sonido: %s | Alimentacion: %s | Cuidados: %s | Racion diaria: %.2f kg",
                nombre, codigo, emitirSonido(), obtenerTipoAlimentacion(),
                describirCuidados(), calcularRacionDiaria()
        );
    }
    
    public void actualizarPeso(double nuevoPeso) {
        validarPeso(nuevoPeso);
        this.peso = nuevoPeso;
    }

   
    public void trasladarHabitat(String nuevoHabitat) {
        validarTexto(nuevoHabitat, "El habitat");
        this.habitat = nuevoHabitat;
    }

    public void actualizarEstadoSalud(EstadoSalud nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado de salud no puede ser nulo.");
        }
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede modificar la salud de un animal retirado.");
        }
        this.estadoSalud = nuevoEstado;
    }

    public void ponerEnObservacion() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede poner en observacion a un animal retirado.");
        }
        this.estadoInventario = EstadoInventario.EN_OBSERVACION;
    }

    public void activar() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede activar a un animal retirado.");
        }
        this.estadoInventario = EstadoInventario.DISPONIBLE;
    }

    public void retirar() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("El animal ya se encuentra retirado.");
        }
        this.estadoInventario = EstadoInventario.RETIRADO;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public String getSexo() {
        return sexo;
    }

    public EstadoSalud getEstadoSalud() {
        return estadoSalud;
    }

    public EstadoInventario getEstadoInventario() {
        return estadoInventario;
    }

    public String getHabitat() {
        return habitat;
    }

    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado de salud: " + estadoSalud);
        System.out.println("Estado de inventario: " + estadoInventario);
        System.out.println("Habitat: " + habitat);
        System.out.println("Sonido: " + emitirSonido());
        System.out.println("Alimentacion: " + obtenerTipoAlimentacion());
        System.out.println("Cuidados: " + describirCuidados());
        System.out.println("Racion diaria estimada: " + String.format("%.2f", calcularRacionDiaria()) + " kg");
    }
}
