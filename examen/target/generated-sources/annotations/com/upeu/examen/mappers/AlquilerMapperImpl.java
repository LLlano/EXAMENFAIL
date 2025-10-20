package com.upeu.examen.mappers;

import com.upeu.examen.dto.AlquilerDTO;
import com.upeu.examen.entity.Alquiler;
import com.upeu.examen.entity.Empresa;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-15T12:02:57-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class AlquilerMapperImpl implements AlquilerMapper {

    @Autowired
    private DetalleAlquilerMapper detalleAlquilerMapper;

    @Override
    public List<AlquilerDTO> toDTOs(List<Alquiler> list) {
        if ( list == null ) {
            return null;
        }

        List<AlquilerDTO> list1 = new ArrayList<AlquilerDTO>( list.size() );
        for ( Alquiler alquiler : list ) {
            list1.add( toDTO( alquiler ) );
        }

        return list1;
    }

    @Override
    public List<Alquiler> toEntityList(List<AlquilerDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Alquiler> list1 = new ArrayList<Alquiler>( list.size() );
        for ( AlquilerDTO alquilerDTO : list ) {
            list1.add( toEntity( alquilerDTO ) );
        }

        return list1;
    }

    @Override
    public AlquilerDTO toDTO(Alquiler alquiler) {
        if ( alquiler == null ) {
            return null;
        }

        AlquilerDTO alquilerDTO = new AlquilerDTO();

        alquilerDTO.setEmpresaId( alquilerEmpresaId( alquiler ) );
        alquilerDTO.setDetalleAlquilers( detalleAlquilerMapper.toDTOs( alquiler.getDetallesAlquiler() ) );
        alquilerDTO.setId( alquiler.getId() );
        alquilerDTO.setFechaSalida( alquiler.getFechaSalida() );
        alquilerDTO.setFechaEntrada( alquiler.getFechaEntrada() );
        alquilerDTO.setObservacion( alquiler.getObservacion() );

        return alquilerDTO;
    }

    @Override
    public Alquiler toEntity(AlquilerDTO alquilerDTO) {
        if ( alquilerDTO == null ) {
            return null;
        }

        Alquiler.AlquilerBuilder alquiler = Alquiler.builder();

        alquiler.empresa( alquilerDTOToEmpresa( alquilerDTO ) );
        alquiler.detallesAlquiler( detalleAlquilerMapper.toEntityList( alquilerDTO.getDetalleAlquilers() ) );
        alquiler.id( alquilerDTO.getId() );
        alquiler.fechaSalida( alquilerDTO.getFechaSalida() );
        alquiler.fechaEntrada( alquilerDTO.getFechaEntrada() );
        alquiler.observacion( alquilerDTO.getObservacion() );

        return alquiler.build();
    }

    private Long alquilerEmpresaId(Alquiler alquiler) {
        Empresa empresa = alquiler.getEmpresa();
        if ( empresa == null ) {
            return null;
        }
        return empresa.getId();
    }

    protected Empresa alquilerDTOToEmpresa(AlquilerDTO alquilerDTO) {
        if ( alquilerDTO == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( alquilerDTO.getEmpresaId() );

        return empresa.build();
    }
}
