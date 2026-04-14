package com.Jofre.JuanPablo.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Jofre.JuanPablo.Model.Evento;

@Repository
public class EventoRepository {

    private List <Evento> listaEventos = new ArrayList<>();
    
    public List <Evento> obtenerEvento(){
        return listaEventos;
    }

    
}
