/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.sistemagestionestudiantes;

/**
 *
 * @author Maria Jose
 */
public class Main {

    public static void main(String[] args) {

        Estudiante estudiante =
                new Estudiante(
                        "C12345",
                        "Ana",
                        "ana@correo.com"
                );

        Curso curso =
                new Curso(
                        "IF1000",
                        "Introducción a la programación"
                );

        System.out.println(estudiante.mostrarInformacion());
        System.out.println(curso.mostrarInformacion());
    }
}