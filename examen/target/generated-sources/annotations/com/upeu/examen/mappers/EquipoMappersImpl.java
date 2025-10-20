package com.upeu.examen.mappers;

import com.upeu.examen.dto.EquipoDTO;
import com.upeu.examen.entity.Equipo;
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
public class EquipoMappersImpl implements EquipoMappers {

    @Override
    public EquipoDTO toDTO(Equipo entity) {
        if ( entity == null ) {
            return null;
        }

        EquipoDTO equipoDTO = new EquipoDTO();

        equipoDTO.setId( entity.getId() );
        equipoDTO.setDescripcion( entity.getDescripcion() );
        equipoDTO.setCantidad( entity.getCantidad() );
        equipoDTO.setPrecio( entity.getPrecio() );

        return equipoDTO;
    }

    @Override
    public Equipo toEntity(EquipoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Equipo.EquipoBuilder equipo = Equipo.builder();

        equipo.id( dto.getId() );
        equipo.descripcion( dto.getDescripcion() );
        equipo.cantidad( dto.getCantidad() );
        equipo.precio( dto.getPrecio() );

        return equipo.build();
    }

    @Override
    public List<EquipoDTO> toDTOs(List<Equipo> list) {
        if ( list == null ) {
            return null;
        }

        List<EquipoDTO> list1 = new ArrayList<EquipoDTO>( list.size() );
        for ( Equipo equipo : list ) {
            list1.add( toDTO( equipo ) );
        }

        return list1;
    }

    @Override
    public List<Equipo> toEntityList(List<EquipoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Equipo> list1 = new ArrayList<Equipo>( list.size() );
        for ( EquipoDTO equipoDTO : list ) {
            list1.add( toEntity( equipoDTO ) );
        }

        return list1;
    }
}
