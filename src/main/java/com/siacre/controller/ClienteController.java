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
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("solicitud", new SolicitudCredito());
        return "clientes/formulario";
    }

    @PostMapping("/guardar_completo")
    public String guardarClienteConCredito(@ModelAttribute("cliente") Cliente cliente,
                                           @ModelAttribute("solicitud") SolicitudCredito solicitud,
                                           HttpSession session) {
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuario");
        cliente.setId_usuario(usuarioLogueado.getId());

        boolean exito = clienteDAO.registrarClienteConCredito(cliente, solicitud);
        if (exito) {
            return "redirect:/clientes?exito=creado";
        } else {
            return "redirect:/clientes/nuevo?error=bd";
        }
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