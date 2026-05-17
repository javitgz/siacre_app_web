package com.siacre.controller;

import com.siacre.dao.UsuarioDAO;
import com.siacre.modelo.Usuario;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam("correo") String correo,
                                @RequestParam("clave") String clave,
                                HttpSession session,
                                Model model) {
        Usuario user = usuarioDAO.validar(correo, clave);
        if (user != null) {
            user.setClave(null); // No guardar contraseña en sesión
            session.setAttribute("usuario", user);
            return "redirect:/usuarios";
        } else {
            model.addAttribute("error", "Credenciales inválidas");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}