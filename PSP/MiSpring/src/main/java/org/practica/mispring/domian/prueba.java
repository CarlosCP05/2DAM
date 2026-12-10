package org.practica.mispring.domian;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/prueba")
public class prueba {

    @RequestMapping()
    public String mostrarPrueba(Model model) {
        model.addAttribute("mensaje", "Hola caracola");
        return "prueba";
    }
}
