package com.spring_app.Controlador;

import com.spring_app.Entidad.Registro;
import com.spring_app.Servicio.RegistroServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/registros")
public class RegistroControlador {

@Autowired
    private RegistroServicio registroServicio;

    //Leer
    @GetMapping
    public String mostrarRegistro(Model model){
        List<Registro> registros = registroServicio.mostrarRegistros();
        model.addAttribute("registros", registros);
        return "/pages/visualizacionMenu";
    }

    //Guardar
        //1. Llamar al formulario
    @GetMapping("/registroMenu")
    public String formularioRegistro(Model model){
        Registro registro = new Registro();
        model.addAttribute("registro", registro);
        return "/pages/registroMenu";
    }

    //2. Enviar datos del formulario a la bd
    @PostMapping("/guardarRegistro")
    public String guardarRegistro(Registro registro){
        registroServicio.guardarRegistro(registro);
        return "redirect:/registros";
    }

    //Actualizar
        @GetMapping("/editarRegistro/{id}")
        public String editarRegistro(Model model, @PathVariable Long id, Model modelo){
        Optional<Registro> registro = registroServicio.buscarRegistroById(id);
        model.addAttribute("registro", registro);
        return "/pages/registroMenu";
}

    //Eliminar
        @GetMapping("/eliminarRegistro/{id}")
        public String eliminarRegistro(@PathVariable Long id){
        registroServicio.eliminarRegistro(id);
        return "redirect:/registros";
}
}
