/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica;

/**
 *
 * @author lauta
 */

public class Profesor {
    private String codigo;
    private String nombre;
    private String especialidad;

    public Profesor(String codigo, String nombre, String especialidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return "Profesor {Codigo=" + codigo + ", Nombre=" + nombre + ", Especialidad=" + especialidad + "}";
    }
}
