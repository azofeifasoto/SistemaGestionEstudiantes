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
    
    public Estudiante(String carnet, String nombre)
    {
        this.carnet = carnet;
        this.nombre = nombre;
    }

    public String getCarnet() {
        return carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public String mostrarInformacion()
    {
        
        return carnet + " - " + nombre;
    }
    
}