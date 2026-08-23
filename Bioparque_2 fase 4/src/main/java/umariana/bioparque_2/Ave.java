 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umariana.bioparque_2;

/**
 *
 * @author ASUS
 */
public class Ave extends Animal {
  
    private double envergadura;
    private boolean puedeVolar;

    public Ave(String codigo, String nombre, int edad, double peso, String sexo,
                EstadoSalud estadoSalud, EstadoInventario estadoInventario, String habitat,
                double envergadura, boolean puedeVolar) {

        super(codigo, nombre, edad, peso, sexo, estadoSalud, estadoInventario, habitat);

        validarEnvergadura(envergadura);
        this.envergadura = envergadura;
        this.puedeVolar = puedeVolar;
    }

    private static void validarEnvergadura(double envergadura) {
        if (envergadura <= 0) {
            throw new IllegalArgumentException("La envergadura debe ser mayor que cero.");
        }
    }

    public double getEnvergadura() {
        return envergadura;
    }

    public boolean isPuedeVolar() {
        return puedeVolar;
    }
    public void actualizarEnvergadura(double nuevaEnvergadura) {
        validarEnvergadura(nuevaEnvergadura);
        this.envergadura = nuevaEnvergadura;
    }


    public void registrarCapacidadDeVuelo(boolean puedeVolar) {
        this.puedeVolar = puedeVolar;
    }

    @Override
    public String emitirSonido() {
        return "Canto o trino propio del ave, segun la especie";
    }

    @Override
    public String obtenerTipoAlimentacion() {
        return "Dieta de ave: insectivora, granivora o carnivora, segun la especie";
    }

    @Override
    public String describirCuidados() {
        return "Aviario con espacio de vuelo, control de plumaje y dieta balanceada";
    }
    @Override
    public double calcularRacionDiaria() {
       return getPeso() * 0.10;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Envergadura: " + envergadura + " m");
        System.out.println("Puede volar: " + (puedeVolar ? "Si" : "No"));
    }
}
