package com.mycompany.bioparque;

public class Mamifero extends Animal {

    private String tipoPelaje;

    public Mamifero(String codigo, String nombre, int edad, double peso, String sexo,
                     EstadoSalud estadoSalud, EstadoInventario estadoInventario, String habitat,
                     String tipoPelaje) {

        super(codigo, nombre, edad, peso, sexo, estadoSalud, estadoInventario, habitat);

        validarTexto(tipoPelaje, "El tipo de pelaje");
        this.tipoPelaje = tipoPelaje;
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    /** Actualiza el tipo de pelaje registrado, con validacion. */
    public void actualizarTipoPelaje(String nuevoTipoPelaje) {
        validarTexto(nuevoTipoPelaje, "El tipo de pelaje");
        this.tipoPelaje = nuevoTipoPelaje;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de pelaje: " + tipoPelaje);
    }
}
