/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.dao;

import com.siacre.conexion.Conexion;
import com.siacre.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la tabla de usuarios
 * @author Javier R. Tamayo
 */
public class UsuarioDAO {
    
    // CREATE - Crear usuario
    public boolean crear (Usuario user){
        String sql = "INSERT INTO usuarios (nombres, apellidos, correo, clave, id_rol, estado) VALUE (?,?,?,?,?,?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, user.getNombres());
            ps.setString(2, user.getApellidos());
            ps.setString(3, user.getCorreo());
            ps.setString(4, user.getClave());
            ps.setInt(5, user.getId_rol());
            ps.setInt(6, user.getEstado());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            System.out.println("Error al crear el usuario: " + e.getMessage());
            return false;
        }
    }
    
    // READ - Listar usuarios activos
    public List<Usuario> listar(){
        List<Usuario> lista = new ArrayList();
        String sql = "SELECT * FROM usuarios WHERE estado = 1";
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)){
            
            while (rs.next()){
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setCorreo(rs.getString("correo"));
                u.setId_rol(rs.getInt("id_rol"));
                u.setEstado(rs.getInt("estado"));
                lista.add(u);
                
            }
        } catch (SQLException e){
            System.out.println("Error al listar usuarios: "+ e.getMessage());
        }
        return lista;
    }
    
    // READ - Obtener usuario por "id"
    public Usuario obtenerPorId(int id){
        String sql = "SELECT * FROM usuarios WHERE id = ? AND estado = 1";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                Usuario u = new Usuario();
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setCorreo(rs.getString("correo"));
                u.setId_rol(rs.getInt("id_rol"));
                u.setEstado(rs.getInt("Estado"));
                return u;
            }
        } catch (SQLException e){
            System.out.println("Error al obtener el usuario: " + e.getMessage());
        }
        return null;
    }
    
    // UPDATE - Actualizar / Modificar usuario
        
    // UPDATE - Editar Usuario
    public boolean editar(Usuario user) {
        String sql;
        boolean actualizarClave = (user.getClave() != null && !user.getClave().isEmpty());
        
        if (actualizarClave) {
            sql = "UPDATE usuarios SET nombres=?, apellidos=?, correo=?, clave=?, id_rol=?, estado=? WHERE id=?";
        } else {
            sql = "UPDATE usuarios SET nombres=?, apellidos=?, correo=?, id_rol=?, estado=? WHERE id=?";
        }
        
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, user.getNombres());
            ps.setString(2, user.getApellidos());
            ps.setString(3, user.getCorreo());
            
            if (actualizarClave) {
                ps.setString(4, user.getClave());
                ps.setInt(5, user.getId_rol());
                ps.setInt(6, user.getEstado());
                ps.setInt(7, user.getId());
            } else {
                ps.setInt(4, user.getId_rol());
                ps.setInt(5, user.getEstado());
                ps.setInt(6, user.getId());
            }
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al editar usuario: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE - Eliminar usuario
    public boolean eliminar(int id) {
        String sql = "UPDATE usuarios SET estado = 0 WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
    
    // AUTH - Validar usuario (login)
    public Usuario validar(String correo, String clave) {
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND clave = ? AND estado = 1";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, correo);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setCorreo(rs.getString("correo"));
                u.setId_rol(rs.getInt("id_rol"));
                u.setEstado(rs.getInt("estado"));
                return u;
            }
        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }
        return null;
    }
}
