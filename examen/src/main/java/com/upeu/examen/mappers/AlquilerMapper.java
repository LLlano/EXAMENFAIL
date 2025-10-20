package com.upeu.examen.mappers;

import com.upeu.examen.dto.AlquilerDTO;
import com.upeu.examen.entity.Alquiler;
import com.upeu.examen.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {DetalleAlquilerMapper.class})
public interface AlquilerMapper extends BaseMappers<Alquiler, AlquilerDTO> {
    @Mapping(source = "empresa.id", target = "empresaId")
    @Mapping(source = "detallesAlquiler", target = "detalleAlquilers")
    AlquilerDTO toDTO(Alquiler alquiler);

    @InheritInverseConfiguration
    Alquiler toEntity(AlquilerDTO alquilerDTO);
}