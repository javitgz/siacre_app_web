/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.conexion;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *Clase para manejar la conexion a la base de datos con MySQL
 * @author Javier R. Tamayo
 */
public class Conexion {
    // Variables
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;
    
    // Bloque estatico que se ejecuta una sola vez al cargar la clase
    static {
        try {
            Properties props = new Properties();
            InputStream input = Conexion.class.getClassLoader()
                    .getResourceAsStream("application.properties");
            
            if (input == null) {
                throw new RuntimeException("No se encontró el archivo application.properties");
            }
            
            props.load(input);
            
            String host = props.getProperty("DB_HOST", "localhost");
            String port = props.getProperty("DB_PORT", "3306");
            String db = props.getProperty("DB_NAME", "siacre_db");
            USER = props.getProperty("DB_USER", "root");
            PASSWORD = props.getProperty("DB_PASSWORD", "");
            String ssl = props.getProperty("DB_SSL", "false");
            String timezone = props.getProperty("DB_TIMEZONE", "UTC");
            
            // CORREGIDO: Ahora incluye el nombre de la base de datos
            URL = String.format("jdbc:mysql://%s:%s/%s?serverTimeZone=%s&useSSL=%s", 
                    host, port, db, timezone, ssl);
            
            input.close();
            
        } catch (Exception e) {
            System.err.println("Error al cargar configuración de BD: " + e.getMessage());
            throw new RuntimeException("No se pudo inicializar la conexión a DB", e);
        }
    }
    
    /**
     * Establece y retorna una conexion a la base de datos
     * @return Connection objeto de conexión
     */
    
    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Se ha conectado correctamente a la base de datos");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectarse con la base de datos: " + e.getMessage());
        }
        return conn;
    }
}
