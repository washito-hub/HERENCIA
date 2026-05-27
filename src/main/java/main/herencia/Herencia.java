/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.herencia;

/**
 *
 * @author BRANDON
 */
public class Herencia {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante(
            "Ana López", 20, "AALP030201",
            "Sistemas", 4
        );

        Docente d1 = new Docente(
            "Carlos Pérez", 40, "CAPE850101",
            "Programación", 12000
        );

        Administrativo a1 = new Administrativo(
            "Laura Gómez", 35, "LAGO890212",
            "Recursos Humanos", "Coordinadora"
        );

        System.out.println();
        e1.mostrarDatosEstudiante();
        System.out.println();
        d1.mostrarDatosDocente();
        System.out.println();
        a1.mostrarDatosAdministrativo();
        System.out.println();
    }
}