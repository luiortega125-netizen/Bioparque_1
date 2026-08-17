package com.mycompany.bioparque;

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

    /** Actualiza la envergadura registrada, con validacion. */
    public void actualizarEnvergadura(double nuevaEnvergadura) {
        validarEnvergadura(nuevaEnvergadura);
        this.envergadura = nuevaEnvergadura;
    }

    /** Registra si el ave puede volar o no (por ejemplo tras una lesion). */
    public void registrarCapacidadDeVuelo(boolean puedeVolar) {
        this.puedeVolar = puedeVolar;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Envergadura: " + envergadura + " m");
        System.out.println("Puede volar: " + (puedeVolar ? "Si" : "No"));
    }
}
