package com.upeu.examen.mappers;

import com.upeu.examen.dto.EmpresaDTO;
import com.upeu.examen.entity.Empresa;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-15T12:02:57-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class EmpresaMappersImpl implements EmpresaMappers {

    @Override
    public EmpresaDTO toDTO(Empresa entity) {
        if ( entity == null ) {
            return null;
        }

        EmpresaDTO empresaDTO = new EmpresaDTO();

        empresaDTO.setId( entity.getId() );
        empresaDTO.setNombre( entity.getNombre() );
        empresaDTO.setDireccion( entity.getDireccion() );
        empresaDTO.setRuc( entity.getRuc() );

        return empresaDTO;
    }

    @Override
    public Empresa toEntity(EmpresaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( dto.getId() );
        empresa.nombre( dto.getNombre() );
        empresa.ruc( dto.getRuc() );
        empresa.direccion( dto.getDireccion() );

        return empresa.build();
    }

    @Override
    public List<EmpresaDTO> toDTOs(List<Empresa> list) {
        if ( list == null ) {
            return null;
        }

        List<EmpresaDTO> list1 = new ArrayList<EmpresaDTO>( list.size() );
        for ( Empresa empresa : list ) {
            list1.add( toDTO( empresa ) );
        }

        return list1;
    }

    @Override
    public List<Empresa> toEntityList(List<EmpresaDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Empresa> list1 = new ArrayList<Empresa>( list.size() );
        for ( EmpresaDTO empresaDTO : list ) {
            list1.add( toEntity( empresaDTO ) );
        }

        return list1;
    }
}
