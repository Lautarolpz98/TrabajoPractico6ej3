/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica;

/**
 *
 * @author lauta
 */


public class Curso {
    private String codigo;
    private String nombre;
    private int cantidadAlumnos;
    private Profesor profesor;

    public Curso(String codigo, String nombre, int cantidadAlumnos, Profesor profesor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidadAlumnos = cantidadAlumnos;
        this.profesor = profesor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadAlumnos() {
        return cantidadAlumnos;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    @Override
    public String toString() {
        return "Curso {Codigo=" + codigo + ", Nombre=" + nombre + ", Alumnos=" + cantidadAlumnos + 
               ", Profesor=" + profesor.getNombre() + "}";
    }
}
