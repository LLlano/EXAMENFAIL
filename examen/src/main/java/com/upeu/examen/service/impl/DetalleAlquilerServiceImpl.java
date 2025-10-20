package com.upeu.examen.service.impl;

import com.upeu.examen.controller.exceptions.ResourceNotFoundException;
import com.upeu.examen.controller.exceptions.ResourceValidationException;
import com.upeu.examen.dto.DetalleAlquilerDTO;
import com.upeu.examen.entity.Alquiler;
import com.upeu.examen.entity.DetalleAlquiler;
import com.upeu.examen.entity.Equipo;
import com.upeu.examen.mappers.AlquilerMapper;
import com.upeu.examen.mappers.DetalleAlquilerMapper;
import com.upeu.examen.repository.AlquilerRepository;
import com.upeu.examen.repository.DetalleAlquilerRepository;
import com.upeu.examen.repository.EquipoRepository;
import com.upeu.examen.service.service.DetalleAlquilerService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DetalleAlquilerServiceImpl implements DetalleAlquilerService {
    private final DetalleAlquilerRepository detalleAlquilerRepository;
    private final DetalleAlquilerMapper detalleAlquilerMapper;
    private final AlquilerRepository alquilerRepository;
    private final EquipoRepository equipoRepository;

    public DetalleAlquilerServiceImpl(DetalleAlquilerRepository detalleAlquilerRepository, DetalleAlquilerMapper detalleAlquilerMapper, EquipoRepository equipoRepository, AlquilerMapper alquilerMapper, AlquilerRepository alquilerRepository) {
        this.detalleAlquilerRepository = detalleAlquilerRepository;
        this.detalleAlquilerMapper = detalleAlquilerMapper;
        this.alquilerRepository = alquilerRepository;
        this.equipoRepository = equipoRepository;
    }

    @Override
    public DetalleAlquilerDTO create(DetalleAlquilerDTO detalleAlquilerDTO) throws ServiceException {
        if(detalleAlquilerDTO==null){
           throw new IllegalArgumentException("El detalleAlquiler no puede ser nulo.");
        }
        if (detalleAlquilerDTO.getCantidad() == null || detalleAlquilerDTO.getCantidad() <= 0){
            throw new ResourceValidationException("La cantidad debe ser mayor que 0");
        }
        if(detalleAlquilerDTO.getPrecio()==null || detalleAlquilerDTO.getPrecio().compareTo(BigDecimal.ZERO)<=0){
           throw new ResourceValidationException("El precio unitario debe ser mayor que 0");
        }
        try {
            DetalleAlquiler detalleAlquiler = detalleAlquilerMapper.toEntity(detalleAlquilerDTO);

            if(detalleAlquilerDTO.getAlquilerId() != null){
                Alquiler alquiler = alquilerRepository.findById(detalleAlquilerDTO.getAlquilerId())
                        .orElseThrow(() -> new ResourceNotFoundException("Alquiler no encontrado con ID: " + detalleAlquilerDTO.getAlquilerId()));
                detalleAlquiler.setAlquiler(alquiler);
            }

            if(detalleAlquilerDTO.getEquiposId() != null){
                Equipo equipo = equipoRepository.findById(detalleAlquilerDTO.getEquiposId())
                        .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado con ID: " + detalleAlquilerDTO.getEquiposId()));
                detalleAlquiler.setEquipo(equipo);
            }

            return detalleAlquilerMapper.toDTO(detalleAlquilerRepository.save(detalleAlquiler));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DetalleAlquilerDTO update(Long aLong, DetalleAlquilerDTO detalleAlquilerDTO) throws ServiceException {
        if (aLong == null || detalleAlquilerDTO == null) {
            throw new IllegalArgumentException("El ID y el detalleAlquiler no pueden ser nulos");
        }
        DetalleAlquiler existente = detalleAlquilerRepository.findById(aLong)
             .orElseThrow(() -> new ResourceNotFoundException("DetalleAlquiler no encontrado con ID: " + aLong));

        if (detalleAlquilerDTO.getCantidad() == null || detalleAlquilerDTO.getCantidad() <= 0){
            throw new ResourceValidationException("La cantidad debe ser mayor que 0");
        }
        if (detalleAlquilerDTO.getPrecio() == null || detalleAlquilerDTO.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ResourceValidationException("El precio debe ser mayor que 0");
        }
        try {
            existente.setCantidad(detalleAlquilerDTO.getCantidad());
            existente.setPrecio(detalleAlquilerDTO.getPrecio());
            if (detalleAlquilerDTO.getAlquilerId() != null) {
                Alquiler alquiler = alquilerRepository.findById(detalleAlquilerDTO.getAlquilerId())
                        .orElseThrow(() -> new ResourceNotFoundException("Alquiler no encontrado con ID: " + detalleAlquilerDTO.getAlquilerId()));
                existente.setAlquiler(alquiler);
            }
            if(detalleAlquilerDTO.getEquiposId()!=null){
                Equipo equipo = equipoRepository.findById(detalleAlquilerDTO.getEquiposId())
                        .orElseThrow(()-> new ResourceNotFoundException("Equipo no encontrado con ID "+aLong));
                existente.setEquipo(equipo);
            }
            DetalleAlquiler actualizado = detalleAlquilerRepository.save(existente);
            return detalleAlquilerMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DetalleAlquilerDTO findById(Long aLong) throws ServiceException {
         if (aLong == null) {
             throw new IllegalArgumentException("El ID no puede ser nulos");
         }
         DetalleAlquiler existente = detalleAlquilerRepository.findById(aLong)
            .orElseThrow(() -> new ResourceNotFoundException("DetalleAlquiler no encontrado con ID: " + aLong));
        try {
            return detalleAlquilerMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
                throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        DetalleAlquiler existente = detalleAlquilerRepository.findById(aLong)
           .orElseThrow(() -> new ResourceNotFoundException("DetalleAlquiler no encontrado con ID: " + aLong));
        try{
            detalleAlquilerRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DetalleAlquilerDTO> findAll() throws ServiceException {
        List<DetalleAlquiler> detalleAlquilers = detalleAlquilerRepository.findAll();
        if (detalleAlquilers.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron detalleAlquilers registrados");
        }

        return detalleAlquilers.stream()
                .map(detalleAlquilerMapper::toDTO)
                .toList();
    }
}
