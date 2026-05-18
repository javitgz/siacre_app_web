package com.siacre.controller;

import com.siacre.dao.UsuarioDAO;
import com.siacre.modelo.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @GetMapping
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioDAO.listar();
        model.addAttribute("usuarios", usuarios);
        return "usuarios/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        boolean exito;
        if (usuario.getId() == 0) {
            exito = usuarioDAO.crear(usuario);
        } else {
            exito = usuarioDAO.editar(usuario);
        }
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        System.out.println("=== EDITAR USUARIO - ID recibido: " + id);

        Usuario usuario = usuarioDAO.obtenerPorId(id);

        if (usuario == null) {
            System.out.println("ERROR: Usuario no encontrado con ID: " + id);
            return "redirect:/usuarios?error=Usuario+no+encontrado";
        }

        System.out.println("Usuario a editar - ID: " + usuario.getId() + ", Nombre: " + usuario.getNombres());
        model.addAttribute("usuario", usuario);

        return "usuarios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable int id, Model model) {
        if (id == 1) {
            model.addAttribute("error", "No se puede eliminar al administrador principal");
            List<Usuario> usuarios = usuarioDAO.listar();
            model.addAttribute("usuarios", usuarios);
            return "usuarios/listar";
        }
        usuarioDAO.eliminar(id);
        return "redirect:/usuarios";
    }
}
