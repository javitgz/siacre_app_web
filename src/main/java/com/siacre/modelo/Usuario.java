/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.modelo;

/**
 * Modelo de datos para la tabla de usuarios
 * @author Javier R. Tamayo
 */
public class Usuario {
    private int id;
    private String nombres;
    private String apellidos;
    private String correo;
    private String clave;
    private int id_rol;
    private int estado = 1; // Valor por defecto
    
    // Constructor vacio
    public Usuario (){}
    
    // Constructor para crear nuevos usuarios
    public Usuario (String nombres, String apellidos, String correo, String clave, int id_rol){
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.clave = clave;
        this.id_rol = id_rol;
        this.estado = 1; // Inicializa por defecto
    }
    
    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public int getId_rol() {
        return id_rol;
    }

    public void setId_rol(int id_rol) {
        this.id_rol = id_rol;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
}
