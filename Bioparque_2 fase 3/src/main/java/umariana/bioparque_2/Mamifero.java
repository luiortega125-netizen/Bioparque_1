/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umariana.bioparque_2;

/**
 *
 * @author ASUS
 */
public class Mamifero extends Animal{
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

