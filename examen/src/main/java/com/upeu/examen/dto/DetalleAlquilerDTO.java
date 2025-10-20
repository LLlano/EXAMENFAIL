package com.upeu.examen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleAlquilerDTO {
    private Long id;
    private BigDecimal precio;
    private Integer cantidad;
    private Long alquilerId;
    private Long equiposId;

}
