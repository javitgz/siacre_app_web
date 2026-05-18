package com.siacre.controller;

import com.siacre.dao.ClienteDAO;
import com.siacre.modelo.Cliente;
import com.siacre.modelo.SolicitudCredito;
import com.siacre.modelo.Usuario;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteDAO clienteDAO = new ClienteDAO();

    @GetMapping
    public String listarClientes(Model model) {
        List<Cliente> clientes = clienteDAO.listar();
        model.addAttribute("clientes", clientes);
        return "clientes/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarWizard(Model model) {
        try {
            System.out.println("=== Entrando a /clientes/nuevo ===");
            return "clientes/wizard";
        } catch (Exception e) {
            System.out.println("ERROR en /clientes/nuevo: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Error al cargar el wizard: " + e.getMessage());
            return "error";
        }
    }

    @PostMapping("/guardar_completo")
    public String guardarClienteConCredito(@RequestParam("jsonData") String jsonData,
            HttpSession session) {
        try {
            Usuario usuarioLogueado = (Usuario) session.getAttribute("usuario");

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonData);

            // 1. Crear cliente con datos del paso 1
            Cliente cliente = new Cliente();
            JsonNode clienteNode = root.get("cliente");
            cliente.setTipo_documento(clienteNode.get("tipo_documento").asText());
            cliente.setDocumento(clienteNode.get("documento").asInt());
            cliente.setNombres(clienteNode.get("nombres").asText());
            cliente.setApellidos(clienteNode.get("apellidos").asText());
            cliente.setCorreo(clienteNode.get("correo").asText());
            cliente.setTelefono(clienteNode.get("telefono").asText());
            cliente.setId_usuario(usuarioLogueado.getId());

            // 2. Crear solicitud de crédito con TODO el JSON en datos_evaluacion
            SolicitudCredito solicitud = new SolicitudCredito();
            solicitud.setMonto(root.get("montoSolicitado").asDouble());

            // Guardar todo el JSON (infoEmpresarial + infoFinanciera años 1 y 2)
            String datosCompletos = mapper.writeValueAsString(root);
            solicitud.setDatos_evaluacion(datosCompletos);

            // Calcular puntaje score (máximo 500)
            int puntaje = calcularPuntajeScore(root);
            solicitud.setPuntaje_score(puntaje);
            solicitud.setEstado(0); // Pendiente

            boolean exito = clienteDAO.registrarClienteConCredito(cliente, solicitud);

            if (exito) {
                session.setAttribute("toast", "Cliente y solicitud registrados exitosamente. Score: " + puntaje);
                session.setAttribute("toastType", "success");
                return "redirect:/clientes";
            } else {
                return "redirect:/clientes/nuevo?toast=❌+Error+al+registrar&type=error";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/clientes/nuevo?toast=❌+Error+en+el+proceso&type=error";
        }
    }

    private int calcularPuntajeScore(JsonNode root) {
        int score = 300; // Base

        try {
            // Análisis de crecimiento de ingresos (máximo +50)
            double ingreso1 = root.get("infoFinancieraAño1").get("totalIngresos").asDouble(0);
            double ingreso2 = root.get("infoFinancieraAño2").get("totalIngresos").asDouble(0);
            if (ingreso2 > ingreso1) {
                score += 50;
            } else if (ingreso2 == ingreso1) {
                score += 25;
            }

            // Análisis de reducción de costos (máximo +50)
            double costo1 = root.get("infoFinancieraAño1").get("totalCostos").asDouble(0);
            double costo2 = root.get("infoFinancieraAño2").get("totalCostos").asDouble(0);
            if (costo2 < costo1) {
                score += 50;
            } else if (costo2 == costo1) {
                score += 25;
            }

            // Análisis de rentabilidad (ingresos - costos - gastos) (máximo +50)
            double gasto1 = root.get("infoFinancieraAño1").get("totalGastos").asDouble(0);
            double gasto2 = root.get("infoFinancieraAño2").get("totalGastos").asDouble(0);
            double utilidad1 = ingreso1 - costo1 - gasto1;
            double utilidad2 = ingreso2 - costo2 - gasto2;
            if (utilidad2 > utilidad1 && utilidad2 > 0) {
                score += 50;
            } else if (utilidad2 > 0) {
                score += 25;
            }

            // Análisis de salud financiera (activos > pasivos) (máximo +50)
            double activos1 = root.get("infoFinancieraAño1").get("activos").asDouble(0);
            double pasivos1 = root.get("infoFinancieraAño1").get("pasivos").asDouble(0);
            double activos2 = root.get("infoFinancieraAño2").get("activos").asDouble(0);
            double pasivos2 = root.get("infoFinancieraAño2").get("pasivos").asDouble(0);

            if (activos2 > pasivos2 && activos2 > activos1) {
                score += 50;
            } else if (activos2 > pasivos2) {
                score += 25;
            }

            // Años de operación (máximo +50)
            double anios = root.get("infoEmpresarial").get("aniosOperacion").asDouble(0);
            if (anios >= 5) {
                score += 50;
            } else if (anios >= 2) {
                score += 25;
            } else if (anios >= 1) {
                score += 10;
            }

        } catch (Exception e) {
            // Si hay error, mantener score base
        }

        return Math.min(score, 500);
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        Cliente cliente = clienteDAO.obtenerPorId(id);
        model.addAttribute("cliente", cliente);
        return "clientes/editar";
    }

    @PostMapping("/actualizar")
    public String actualizarCliente(@ModelAttribute Cliente cliente) {
        clienteDAO.editar(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable int id) {
        clienteDAO.eliminar(id);
        return "redirect:/clientes";
    }

    @GetMapping("/ver/{id}")
    public String verCliente(@PathVariable int id, Model model) {
        Cliente cliente = clienteDAO.obtenerPorId(id);
        model.addAttribute("cliente", cliente);
        return "clientes/ver";
    }
}
