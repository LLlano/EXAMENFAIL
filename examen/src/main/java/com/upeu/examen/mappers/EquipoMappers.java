package com.upeu.examen.mappers;

import com.upeu.examen.dto.EquipoDTO;
import com.upeu.examen.entity.Equipo;
import com.upeu.examen.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipoMappers extends BaseMappers<Equipo, EquipoDTO> {
}
