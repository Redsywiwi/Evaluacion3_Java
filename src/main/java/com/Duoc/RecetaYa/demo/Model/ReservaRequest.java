package com.Duoc.RecetaYa.demo.Model;

import lombok.Data;

@Data
public class ReservaRequest {
    private String recetaId;
    private String medicamentoId;
    private int cantidad;
}
