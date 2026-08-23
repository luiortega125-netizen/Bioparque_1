/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umariana.bioparque_2;

/**
 *
 * @author ASUS
 */
public class Reptil extends Animal {
    private String tipoEscamas;

    public Reptil(String codigo, String nombre, int edad, double peso, String sexo,
                   EstadoSalud estadoSalud, EstadoInventario estadoInventario, String habitat,
                   String tipoEscamas) {

        super(codigo, nombre, edad, peso, sexo, estadoSalud, estadoInventario, habitat);

        validarTexto(tipoEscamas, "El tipo de escamas");
        this.tipoEscamas = tipoEscamas;
    }

    public String getTipoEscamas() {
        return tipoEscamas;
    }

    public void actualizarTipoEscamas(String nuevoTipoEscamas) {
        validarTexto(nuevoTipoEscamas, "El tipo de escamas");
        this.tipoEscamas = nuevoTipoEscamas;
    }

    @Override
    public String emitirSonido() {
        return "Siseo o silbido bajo (la mayoria de reptiles son practicamente silenciosos)";
    }

    @Override
    public String obtenerTipoAlimentacion() {
        return "Dieta de reptil: carnivora o insectivora, de baja frecuencia";
    }

    @Override
    public String describirCuidados() {
        return "Control de temperatura y humedad del terrario, exposicion controlada a UV";
    }

    @Override
    public double calcularRacionDiaria() {
        return getPeso() * 0.02;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de escamas: " + tipoEscamas);
    }
}
