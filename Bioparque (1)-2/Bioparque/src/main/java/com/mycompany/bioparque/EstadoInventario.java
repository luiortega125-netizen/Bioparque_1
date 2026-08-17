package com.mycompany.bioparque;

/**
 * Estados posibles de un animal dentro del inventario del bioparque.
 *
 * Regla de negocio (Decision obligatoria):
 * Un animal RETIRADO no se elimina fisicamente del ArrayList, solo cambia
 * de estado. Esto permite conservar su informacion e historial y seguir
 * consultandolo por su codigo.
 */
public enum EstadoInventario {
    DISPONIBLE,
    NO_DISPONIBLE,
    EN_CUARENTENA,
    EN_OBSERVACION,
    RETIRADO
}
