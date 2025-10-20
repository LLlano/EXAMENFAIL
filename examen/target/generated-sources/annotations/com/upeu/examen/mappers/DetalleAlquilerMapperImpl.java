package com.upeu.examen.mappers;

import com.upeu.examen.dto.DetalleAlquilerDTO;
import com.upeu.examen.entity.Alquiler;
import com.upeu.examen.entity.DetalleAlquiler;
import com.upeu.examen.entity.Equipo;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-15T12:02:56-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class DetalleAlquilerMapperImpl implements DetalleAlquilerMapper {

    @Override
    public List<DetalleAlquilerDTO> toDTOs(List<DetalleAlquiler> list) {
        if ( list == null ) {
            return null;
        }

        List<DetalleAlquilerDTO> list1 = new ArrayList<DetalleAlquilerDTO>( list.size() );
        for ( DetalleAlquiler detalleAlquiler : list ) {
            list1.add( toDTO( detalleAlquiler ) );
        }

        return list1;
    }

    @Override
    public List<DetalleAlquiler> toEntityList(List<DetalleAlquilerDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<DetalleAlquiler> list1 = new ArrayList<DetalleAlquiler>( list.size() );
        for ( DetalleAlquilerDTO detalleAlquilerDTO : list ) {
            list1.add( toEntity( detalleAlquilerDTO ) );
        }

        return list1;
    }

    @Override
    public DetalleAlquilerDTO toDTO(DetalleAlquiler detalleAlquiler) {
        if ( detalleAlquiler == null ) {
            return null;
        }

        DetalleAlquilerDTO detalleAlquilerDTO = new DetalleAlquilerDTO();

        detalleAlquilerDTO.setAlquilerId( detalleAlquilerAlquilerId( detalleAlquiler ) );
        detalleAlquilerDTO.setEquiposId( detalleAlquilerEquipoId( detalleAlquiler ) );
        detalleAlquilerDTO.setId( detalleAlquiler.getId() );
        detalleAlquilerDTO.setPrecio( detalleAlquiler.getPrecio() );
        detalleAlquilerDTO.setCantidad( detalleAlquiler.getCantidad() );

        return detalleAlquilerDTO;
    }

    @Override
    public DetalleAlquiler toEntity(DetalleAlquilerDTO detalleAlquilerDTO) {
        if ( detalleAlquilerDTO == null ) {
            return null;
        }

        DetalleAlquiler.DetalleAlquilerBuilder detalleAlquiler = DetalleAlquiler.builder();

        detalleAlquiler.alquiler( detalleAlquilerDTOToAlquiler( detalleAlquilerDTO ) );
        detalleAlquiler.equipo( detalleAlquilerDTOToEquipo( detalleAlquilerDTO ) );
        detalleAlquiler.id( detalleAlquilerDTO.getId() );
        detalleAlquiler.cantidad( detalleAlquilerDTO.getCantidad() );
        detalleAlquiler.precio( detalleAlquilerDTO.getPrecio() );

        return detalleAlquiler.build();
    }

    private Long detalleAlquilerAlquilerId(DetalleAlquiler detalleAlquiler) {
        Alquiler alquiler = detalleAlquiler.getAlquiler();
        if ( alquiler == null ) {
            return null;
        }
        return alquiler.getId();
    }

    private Long detalleAlquilerEquipoId(DetalleAlquiler detalleAlquiler) {
        Equipo equipo = detalleAlquiler.getEquipo();
        if ( equipo == null ) {
            return null;
        }
        return equipo.getId();
    }

    protected Alquiler detalleAlquilerDTOToAlquiler(DetalleAlquilerDTO detalleAlquilerDTO) {
        if ( detalleAlquilerDTO == null ) {
            return null;
        }

        Alquiler.AlquilerBuilder alquiler = Alquiler.builder();

        alquiler.id( detalleAlquilerDTO.getAlquilerId() );

        return alquiler.build();
    }

    protected Equipo detalleAlquilerDTOToEquipo(DetalleAlquilerDTO detalleAlquilerDTO) {
        if ( detalleAlquilerDTO == null ) {
            return null;
        }

        Equipo.EquipoBuilder equipo = Equipo.builder();

        equipo.id( detalleAlquilerDTO.getEquiposId() );

        return equipo.build();
    }
}
