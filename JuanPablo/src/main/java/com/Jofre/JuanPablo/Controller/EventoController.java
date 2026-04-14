package com.Jofre.JuanPablo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Jofre.JuanPablo.Service.EventoService;

@RestController
@RequestMapping("Eventos")

public class EventoController {
    
    @Autowired
    private EventoService eventoService;

    //Creamos el metodo de listar
}
