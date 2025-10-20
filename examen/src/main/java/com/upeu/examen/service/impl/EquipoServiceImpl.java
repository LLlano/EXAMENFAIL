package com.upeu.examen.service.impl;

import com.upeu.examen.controller.exceptions.ResourceNotFoundException;
import com.upeu.examen.dto.EquipoDTO;
import com.upeu.examen.entity.Equipo;
import com.upeu.examen.mappers.EquipoMappers;
import com.upeu.examen.repository.EquipoRepository;
import com.upeu.examen.service.service.EquipoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EquipoServiceImpl implements EquipoService {
    private final EquipoRepository equipoRepository;
    private final EquipoMappers equipoMappers;

    public EquipoServiceImpl(EquipoRepository equipoRepository, EquipoMappers equipoMappers) {
        this.equipoRepository = equipoRepository;
        this.equipoMappers = equipoMappers;
    }
    @Override
    public EquipoDTO create(EquipoDTO equipoDTO) throws ServiceException {
        try {
            Equipo equipo = equipoMappers.toEntity(equipoDTO);
            Equipo equipoSaved = equipoRepository.save(equipo);
            return equipoMappers.toDTO(equipoSaved);
        }catch (Exception e) {
            throw new ServiceException("Error al crear equipo: "+e.getMessage());
        }
    }

    @Override
    public EquipoDTO update(Long aLong, EquipoDTO equipoDTO) throws ServiceException {
        try {
            Equipo equipo1 = equipoRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la equipo"));
            equipo1.setDescripcion(equipoDTO.getDescripcion());
            equipo1.setCantidad(equipoDTO.getCantidad());
            equipo1.setPrecio(equipoDTO.getPrecio());
            return equipoMappers.toDTO(equipoRepository.save(equipo1));
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al actualizar equipo: "+e);
        }
    }

    @Override
    public EquipoDTO findById(Long aLong) throws ServiceException {
        try {
            Equipo equipo1 = equipoRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la equipo"));
            return equipoMappers.toDTO(equipo1);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer la equipo con id: "+ aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!equipoRepository.findById(aLong).isPresent()) {
                throw new ServiceException("No existe la equipo");
            }
            equipoRepository.deleteById(aLong);
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Error al eliminar el equipo co id: "+aLong, e);
        }
    }

    @Override
    public List<EquipoDTO> findAll() throws ServiceException {
        try {
            return equipoMappers.toDTOs(equipoRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Erro al listar los equipos "+ e);
        }
    }
}
