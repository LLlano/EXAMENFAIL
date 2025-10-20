package com.upeu.examen.mappers;


import com.upeu.examen.dto.DetalleAlquilerDTO;
import com.upeu.examen.entity.DetalleAlquiler;
import com.upeu.examen.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DetalleAlquilerMapper extends BaseMappers<DetalleAlquiler, DetalleAlquilerDTO> {
    @Mapping(source = "alquiler.id", target = "alquilerId")
    @Mapping(source = "equipo.id", target = "equiposId")
    DetalleAlquilerDTO toDTO(DetalleAlquiler detalleAlquiler);

    @InheritInverseConfiguration
    DetalleAlquiler toEntity(DetalleAlquilerDTO detalleAlquilerDTO);
}
