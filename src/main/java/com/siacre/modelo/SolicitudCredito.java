/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.modelo;

/**
 * Modelo de datos para la tabla solicitudCredito
 * @author Javier R. Tamayo
 */
public class SolicitudCredito {
    private int id;
    private double monto; // Monto aprobado
    private String datos_evaluacion; // JSON con todos los datos cualitativos y cuantitativos de la evaluación
    private double puntaje_score; // Resultado del puntaje establecido con maximo de 500 puntos
    private int estado; // 0: Pendiente, 1: Aprobado, 2: Rechazado
    private int id_cliente; // id del cliente relacionado con la solicitud
    
    // Constructor vacio
    public SolicitudCredito(){}
    
    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getDatos_evaluacion() {
        return datos_evaluacion;
    }

    public void setDatos_evaluacion(String datos_evaluacion) {
        this.datos_evaluacion = datos_evaluacion;
    }

    public double getPuntaje_score() {
        return puntaje_score;
    }

    public void setPuntaje_score(double puntaje_score) {
        this.puntaje_score = puntaje_score;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }
    
}



