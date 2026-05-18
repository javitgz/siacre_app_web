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
            user.setClave(null); // No guarda contraseña en sesión
            session.setAttribute("usuario", user);
            session.setAttribute("toast", "¡Bienvenido " + user.getNombres() + "!");
            session.setAttribute("toastType", "success");
            return "redirect:/usuarios";
        } else {
            return "redirect:/login?error=Credenciales+invalidas";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}