package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


import lombok.Data;

@Data
public class FuncionDTO {

    private int id;
    private int peliculaId;
    private int salaId;
    private LocalDate fecha;      
    private LocalTime hora;       
    private double precio;

    private List<ButacaDTO> butacas;

    public FuncionDTO(int peliculaId, int salaId, LocalDate fecha, LocalTime hora, double precio,
                      List<ButacaDTO> butacas) {
        this.peliculaId = peliculaId;
        this.salaId = salaId;
        this.fecha = fecha;
        this.hora = hora;
        this.precio = precio;
        this.butacas = butacas;
    }

    public FuncionDTO() {}

}
