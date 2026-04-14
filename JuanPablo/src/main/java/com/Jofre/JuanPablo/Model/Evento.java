package com.Jofre.JuanPablo.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Evento {

    private int id;
    private String nombre;
    private String descripcion;
    private String tipo_evento;
    private String fecha_realizacion;
    private String ubicacion;
    private int capacidad_participantes;
    
}
