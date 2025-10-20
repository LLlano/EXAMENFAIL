package com.upeu.examen.mappers;

import com.upeu.examen.dto.EmpresaDTO;
import com.upeu.examen.entity.Empresa;
import com.upeu.examen.entity.Equipo;
import com.upeu.examen.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMappers extends BaseMappers<Empresa, EmpresaDTO> {
}
