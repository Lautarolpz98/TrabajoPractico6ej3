/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionacademica;

/**
 *
 * @author lauta
 */
public class GestionAcademica {

    public static void main(String[] args) {
        Universidad universidad = new Universidad("Universidad del Horizonte");

        Profesor prof1 = new Profesor("P001", "Laura Gomez", "Matematica");
        Profesor prof2 = new Profesor("P002", "Carlos Ruiz", "Historia");
        Profesor prof3 = new Profesor("P003", "Sofia Fernandez", "Programacion");

        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);

        Curso curso1 = new Curso("C101", "Algebra", 30, prof1);
        Curso curso2 = new Curso("C102", "Historia Moderna", 25, prof2);
        Curso curso3 = new Curso("C103", "Fundamentos de Programacion", 35, prof3);
        Curso curso4 = new Curso("C104", "Calculo I", 40, prof1);

        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);

        System.out.println("===== Cursos disponibles =====");
        universidad.listarCursos();

        System.out.println("\n===== Profesores registrados =====");
        universidad.listarProfesores();

        System.out.println("\n===== Buscar curso por codigo =====");
        Curso encontrado = universidad.buscarCursoPorCodigo("C103");
        if (encontrado != null) {
            System.out.println("Curso encontrado: " + encontrado);
        } else {
            System.out.println("Curso no encontrado.");
        }

        System.out.println("\n===== Buscar profesor por codigo =====");
        Profesor profesorBuscado = universidad.buscarProfesorPorCodigo("P002");
        if (profesorBuscado != null) {
            System.out.println("Profesor encontrado: " + profesorBuscado);
        } else {
            System.out.println("Profesor no encontrado.");
        }

        System.out.println("\n===== Cursos del profesor Laura Gomez =====");
        universidad.listarCursosPorProfesor("P001");
    }
}
