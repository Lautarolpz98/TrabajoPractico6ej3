/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica;

import java.util.ArrayList;

/**
 *
 * @author lauta
 */

public class Universidad {
    private String nombre;
    private ArrayList<Profesor> profesores;
    private ArrayList<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public void agregarProfesor(Profesor profesor) {
        profesores.add(profesor);
    }

    public void agregarCurso(Curso curso) {
        cursos.add(curso);
    }

    public void listarProfesores() {
        for (Profesor p : profesores) {
            System.out.println(p);
        }
    }

    public void listarCursos() {
        for (Curso c : cursos) {
            System.out.println(c);
        }
    }

    public Profesor buscarProfesorPorCodigo(String codigo) {
        for (Profesor p : profesores) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    public void listarCursosPorProfesor(String codigoProfesor) {
        for (Curso c : cursos) {
            if (c.getProfesor().getCodigo().equalsIgnoreCase(codigoProfesor)) {
                System.out.println(c);
            }
        }
    }
}
