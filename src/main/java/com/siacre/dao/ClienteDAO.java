/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.dao;

import com.siacre.conexion.Conexion;
import com.siacre.modelo.Cliente;
import com.siacre.modelo.SolicitudCredito;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la tabla de clientes
 *
 * @author Javier R. Tamayo
 */
public class ClienteDAO {

    // Registrar Cliente con Solicitud de Crédito (Transacción)
    public boolean registrarClienteConCredito(Cliente cliente, SolicitudCredito solicitud) {
        Connection con = null;
        PreparedStatement psCliente = null;
        PreparedStatement psCredito = null;
        ResultSet rs = null;

        String sqlCliente = "INSERT INTO clientes (tipo_documento, documento, nombres, apellidos, correo, telefono, id_usuario) VALUES (?,?,?,?,?,?,?)";
        String sqlCredito = "INSERT INTO solicitudCredito (monto, datos_evaluacion, puntaje_score, estado, id_cliente) VALUES (?,?,?,?,?)";

        try {
            con = Conexion.conectar();
            con.setAutoCommit(false); // Iniciamos transacción

            // 1. Insertar Cliente
            psCliente = con.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);
            psCliente.setString(1, cliente.getTipo_documento());
            psCliente.setInt(2, cliente.getDocumento());
            psCliente.setString(3, cliente.getNombres());
            psCliente.setString(4, cliente.getApellidos());
            psCliente.setString(5, cliente.getCorreo());
            psCliente.setString(6, cliente.getTelefono());
            psCliente.setInt(7, cliente.getId_usuario());

            int filasCliente = psCliente.executeUpdate();

            if (filasCliente > 0) {
                rs = psCliente.getGeneratedKeys();
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);

                    // 2. Insertar Solicitud de Crédito
                    psCredito = con.prepareStatement(sqlCredito);
                    psCredito.setDouble(1, solicitud.getMonto());
                    psCredito.setString(2, solicitud.getDatos_evaluacion());
                    psCredito.setDouble(3, solicitud.getPuntaje_score());
                    psCredito.setInt(4, 0); // Estado: Pendiente
                    psCredito.setInt(5, idGenerado);
                    psCredito.executeUpdate();
                }
            }

            con.commit(); // Confirmamos transacción
            return true;

        } catch (SQLException e) {
            try {
                if (con != null) {
                    con.rollback(); // Revertimos cambios
                }
            } catch (SQLException ex) {
                System.out.println("Error en Rollback: " + ex.getMessage());
            }
            System.out.println("Error al registrar cliente con crédito: " + e.getMessage());
            return false;
        } finally {
            // Cerrar recursos
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (psCliente != null) {
                    psCliente.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (psCredito != null) {
                    psCredito.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
            }
        }
    }

    // READ - Listar todos los clientes
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection con = Conexion.conectar(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setTipo_documento(rs.getString("tipo_documento"));
                c.setDocumento(rs.getInt("documento"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setId_usuario(rs.getInt("id_usuario"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // READ - Obtener cliente por ID
    public Cliente obtenerPorId(int id) {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setTipo_documento(rs.getString("tipo_documento"));
                c.setDocumento(rs.getInt("documento"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setId_usuario(rs.getInt("id_usuario"));
                return c;
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener cliente: " + e.getMessage());
        }
        return null;
    }

    // UPDATE - Editar cliente
    public boolean editar(Cliente c) {
        String sql = "UPDATE clientes SET tipo_documento=?, documento=?, nombres=?, apellidos=?, correo=?, telefono=? WHERE id=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getTipo_documento());
            ps.setInt(2, c.getDocumento());
            ps.setString(3, c.getNombres());
            ps.setString(4, c.getApellidos());
            ps.setString(5, c.getCorreo());
            ps.setString(6, c.getTelefono());
            ps.setInt(7, c.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al editar cliente: " + e.getMessage());
            return false;
        }
    }

    // DELETE - Eliminar cliente
    // DELETE - Eliminar cliente y su solicitud de crédito
    public boolean eliminar(int id) {
        Connection con = null;
        PreparedStatement psSolicitud = null;
        PreparedStatement psCliente = null;

        try {
            con = Conexion.conectar();
            con.setAutoCommit(false);

            // 1. Eliminar solicitud de crédito asociada
            String sqlSolicitud = "DELETE FROM solicitudCredito WHERE id_cliente = ?";
            psSolicitud = con.prepareStatement(sqlSolicitud);
            psSolicitud.setInt(1, id);
            psSolicitud.executeUpdate();

            // 2. Eliminar cliente
            String sqlCliente = "DELETE FROM clientes WHERE id = ?";
            psCliente = con.prepareStatement(sqlCliente);
            psCliente.setInt(1, id);
            int filas = psCliente.executeUpdate();

            con.commit();
            return filas > 0;

        } catch (SQLException e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
            }
            System.out.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        } finally {
            try {
                if (psSolicitud != null) {
                    psSolicitud.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (psCliente != null) {
                    psCliente.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
            }
        }
    }

}
