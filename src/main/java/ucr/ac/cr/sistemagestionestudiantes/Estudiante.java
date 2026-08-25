/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ucr.ac.cr.sistemagestionestudiantes;

/**
 *
 * @author Maria Jose
 */
public class Estudiante {

    private String carnet;
    private String nombre;
    private String correo;

   public Estudiante(String carnet, String nombre, String correo) {

    if (carnet == null || carnet.isBlank()) {
        throw new IllegalArgumentException(
                "El carnet no puede estar vacío"
        );
    }

    if (nombre == null || nombre.isBlank()) {
        throw new IllegalArgumentException(
                "El nombre no puede estar vacío"
        );
    }

    this.carnet = carnet;
    this.nombre = nombre;
    this.correo = correo;
}

    public String getCarnet() {
        return carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

   public String mostrarInformacion() {
    return "Carnet: " + carnet
            + " | Nombre: " + nombre
            + " | Correo: " + correo;
   }
}