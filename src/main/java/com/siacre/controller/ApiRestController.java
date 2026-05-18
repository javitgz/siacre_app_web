/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siacre.controller;

import com.siacre.dao.ClienteDAO;
import com.siacre.dao.UsuarioDAO;
import com.siacre.modelo.Cliente;
import com.siacre.modelo.SolicitudCredito;
import com.siacre.modelo.Usuario;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST
 * Todas las APIs devuelven JSON
 * @author Javier R. Tamayo
 */

@RestController
@RequestMapping("/api")
public class ApiRestController {
    
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ObjectMapper mapper = new ObjectMapper();
    
    // ================== AUTENTICACION ==================
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credenciales){
        String correo = credenciales.get("correo");
        String clave = credenciales.get("clave");
        
        Usuario user = usuarioDAO.validar(correo, clave);
        
        Map<String, Object> response = new HashMap<>();
        if (user != null){
            user.setClave(null); // No volver la clave
            response.put("status", "success");
            response.put("usuario", user);
            return ResponseEntity.ok(response);
        }else {
            response.put("status", "error");
            response.put("message", "Credenciales invalidad");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    // ================== USUARIOS CRUD ==================
    
    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> ListarUsuarios(){
        List<Usuario> usuarios = usuarioDAO.listar();
        // Limpiar claves por seguridad
        usuarios.forEach(u -> u.setClave(null));
        return ResponseEntity.ok(usuarios);
    }
    
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerUsuario(@PathVariable int id) {
        Usuario usuario = usuarioDAO.obtenerPorId(id);
        if (usuario != null) {
            usuario.setClave(null);
            return ResponseEntity.ok(usuario);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/usuarios")
    public ResponseEntity<Map<String, Object>> crearUsuario(@RequestBody Usuario usuario) {
        System.out.println("=== API REST: crearUsuario llamado===");
        System.out.println("Usuario recibido: " + usuario.getNombres());
        boolean creado = usuarioDAO.crear(usuario);
        Map<String, Object> response = new HashMap<>();
        if (creado) {
            response.put("status", "success");
            response.put("message", "Usuario creado exitosamente");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        response.put("message", "Error al crear usuario");
        return ResponseEntity.badRequest().body(response);
    }
    
    @PutMapping("/usuarios/{id}")
    public ResponseEntity<Map<String, Object>> editarUsuario(@PathVariable int id, @RequestBody Usuario usuario) {
        usuario.setId(id);
        boolean editado = usuarioDAO.editar(usuario);
        Map<String, Object> response = new HashMap<>();
        if (editado) {
            response.put("status", "success");
            response.put("message", "Usuario actualizado exitosamente");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        response.put("message", "Error al actualizar usuario");
        return ResponseEntity.badRequest().body(response);
    }
    
    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Map<String, Object>> eliminarUsuario(@PathVariable int id) {
        Map<String, Object> response = new HashMap<>();
        if (id == 1) {
            response.put("status", "error");
            response.put("message", "No se puede eliminar al administrador principal");
            return ResponseEntity.badRequest().body(response);
        }
        boolean eliminado = usuarioDAO.eliminar(id);
        if (eliminado) {
            response.put("status", "success");
            response.put("message", "Usuario eliminado exitosamente");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        response.put("message", "Error al eliminar usuario");
        return ResponseEntity.badRequest().body(response);
    }

    // ==================== CLIENTES CRUD ====================
    
    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> listarClientes() {
        List<Cliente> clientes = clienteDAO.listar();
        return ResponseEntity.ok(clientes);
    }
    
    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> obtenerCliente(@PathVariable int id) {
        Cliente cliente = clienteDAO.obtenerPorId(id);
        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/clientes/{id}")
    public ResponseEntity<Map<String, Object>> editarCliente(@PathVariable int id, @RequestBody Cliente cliente) {
        cliente.setId(id);
        boolean editado = clienteDAO.editar(cliente);
        Map<String, Object> response = new HashMap<>();
        if (editado) {
            response.put("status", "success");
            response.put("message", "Cliente actualizado exitosamente");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        response.put("message", "Error al actualizar cliente");
        return ResponseEntity.badRequest().body(response);
    }
    
    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Map<String, Object>> eliminarCliente(@PathVariable int id) {
        boolean eliminado = clienteDAO.eliminar(id);
        Map<String, Object> response = new HashMap<>();
        if (eliminado) {
            response.put("status", "success");
            response.put("message", "Cliente eliminado exitosamente");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        response.put("message", "Error al eliminar cliente");
        return ResponseEntity.badRequest().body(response);
    }
    
    // ==================== REGISTRO COMPLETO (WIZARD) ====================
    
    @PostMapping("/clientes/registro-completo")
    public ResponseEntity<Map<String, Object>> registroCompleto(@RequestBody String jsonData) {
        Map<String, Object> response = new HashMap<>();
        try {
            JsonNode root = mapper.readTree(jsonData);
            
            // Crear cliente
            Cliente cliente = new Cliente();
            JsonNode clienteNode = root.get("cliente");
            if (clienteNode != null) {
                cliente.setTipo_documento(clienteNode.get("tipo_documento").asText());
                cliente.setDocumento(clienteNode.get("documento").asInt());
                cliente.setNombres(clienteNode.get("nombres").asText());
                cliente.setApellidos(clienteNode.get("apellidos").asText());
                cliente.setCorreo(clienteNode.get("correo").asText());
                cliente.setTelefono(clienteNode.get("telefono").asText());
                cliente.setId_usuario(1); // Usuario por defecto (admin)
            }
            
            // Crear solicitud de crédito
            SolicitudCredito solicitud = new SolicitudCredito();
            solicitud.setMonto(root.get("montoSolicitado").asDouble());
            solicitud.setDatos_evaluacion(jsonData);
            
            // Calcular puntaje score
            int puntaje = calcularPuntajeScore(root);
            solicitud.setPuntaje_score(puntaje);
            solicitud.setEstado(0); // Pendiente
            
            boolean exito = clienteDAO.registrarClienteConCredito(cliente, solicitud);
            
            if (exito) {
                response.put("status", "success");
                response.put("message", "Cliente y solicitud registrados exitosamente");
                response.put("puntaje_score", puntaje);
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Error al registrar en la base de datos");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Error procesando la solicitud: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    private int calcularPuntajeScore(JsonNode root) {
        int score = 300;
        try {
            double ingreso1 = root.get("infoFinancieraAño1").get("totalIngresos").asDouble(0);
            double ingreso2 = root.get("infoFinancieraAño2").get("totalIngresos").asDouble(0);
            if (ingreso2 > ingreso1) score += 50;
            
            double costo1 = root.get("infoFinancieraAño1").get("totalCostos").asDouble(0);
            double costo2 = root.get("infoFinancieraAño2").get("totalCostos").asDouble(0);
            if (costo2 < costo1) score += 50;
            
            double activos2 = root.get("infoFinancieraAño2").get("activos").asDouble(0);
            double pasivos2 = root.get("infoFinancieraAño2").get("pasivos").asDouble(0);
            if (activos2 > pasivos2) score += 50;
            
            double anios = root.get("infoEmpresarial").get("aniosOperacion").asDouble(0);
            if (anios >= 5) score += 50;
            else if (anios >= 2) score += 25;
        } catch (Exception e) { }
        return Math.min(score, 500);
    }
    
}
