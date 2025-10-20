package com.upeu.examen.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="TBL_EMPRESAS")
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE", unique = true, nullable = false, length = 100)
    private String nombre;
    @Column(name = "RUC", unique = true, nullable = false, length = 20)
    private String ruc;
    @Column(name = "DIRECCION", unique = true, nullable = false, length = 200)
    private String direccion;
}
