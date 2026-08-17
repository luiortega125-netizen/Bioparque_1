package com.mycompany.bioparque;

/**
 * Clase base abstracta para todos los animales del bioparque.
 *
 * FASE 2 - ENCAPSULAMIENTO:
 * - Todos los atributos son private. El estado solo se puede leer mediante
 *   getters o modificar mediante metodos con intencion de dominio, nunca
 *   mediante setters genericos.
 * - El codigo es inmutable: se expone getCodigo() pero no existe setCodigo().
 * - Toda modificacion valida sus datos y lanza IllegalArgumentException
 *   ante un valor invalido, en lugar de aceptarlo silenciosamente.
 */
public abstract class Animal {

    // ---------- Atributos (encapsulados) ----------
    private final String codigo;          // Inmutable: no se puede cambiar despues de crear el animal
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

    // ---------- Validaciones reutilizables ----------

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

    // ---------- Metodos con intencion de dominio ----------

    /**
     * Actualiza el peso del animal. Regla de negocio: el peso siempre
     * debe ser mayor que cero.
     */
    public void actualizarPeso(double nuevoPeso) {
        validarPeso(nuevoPeso);
        this.peso = nuevoPeso;
    }

    /**
     * Traslada al animal a un nuevo habitat dentro del bioparque.
     */
    public void trasladarHabitat(String nuevoHabitat) {
        validarTexto(nuevoHabitat, "El habitat");
        this.habitat = nuevoHabitat;
    }

    /**
     * Cambia el estado de salud del animal (por ejemplo al ingresar o
     * salir de tratamiento).
     */
    public void actualizarEstadoSalud(EstadoSalud nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado de salud no puede ser nulo.");
        }
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede modificar la salud de un animal retirado.");
        }
        this.estadoSalud = nuevoEstado;
    }

    /**
     * Pone al animal en observacion. No se permite si el animal ya esta
     * retirado del inventario.
     */
    public void ponerEnObservacion() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede poner en observacion a un animal retirado.");
        }
        this.estadoInventario = EstadoInventario.EN_OBSERVACION;
    }

    /**
     * Regresa al animal al estado DISPONIBLE, por ejemplo al finalizar
     * una observacion o cuarentena.
     */
    public void activar() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("No se puede activar a un animal retirado.");
        }
        this.estadoInventario = EstadoInventario.DISPONIBLE;
    }

    /**
     * Retira al animal del inventario activo.
     *
     * Decision obligatoria: retirar() NO elimina fisicamente el objeto
     * del ArrayList, solo cambia su estado a RETIRADO. El animal
     * permanece registrado, conserva su informacion e historial y puede
     * seguir siendo consultado por su codigo.
     */
    public void retirar() {
        if (this.estadoInventario == EstadoInventario.RETIRADO) {
            throw new IllegalStateException("El animal ya se encuentra retirado.");
        }
        this.estadoInventario = EstadoInventario.RETIRADO;
    }

    // ---------- Getters (sin setters genericos) ----------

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
    }
}
