package com.upeu.examen.service.impl;

import com.upeu.examen.controller.exceptions.ResourceNotFoundException;
import com.upeu.examen.dto.EmpresaDTO;
import com.upeu.examen.entity.Empresa;
import com.upeu.examen.mappers.EmpresaMappers;
import com.upeu.examen.repository.EmpresaRepository;
import com.upeu.examen.service.service.EmpresaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmpresaServiceImpl implements EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final EmpresaMappers empresaMappers;

    public EmpresaServiceImpl(EmpresaRepository empresaRepository, EmpresaMappers empresaMappers) {
        this.empresaRepository = empresaRepository;
        this.empresaMappers = empresaMappers;
    }
    @Override
    public EmpresaDTO create(EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresa = empresaMappers.toEntity(empresaDTO);
            Empresa empresaSaved = empresaRepository.save(empresa);
            return empresaMappers.toDTO(empresaSaved);
        }catch (Exception e) {
            throw new ServiceException("Erro al crear empresa: "+e.getMessage());
        }
    }

    @Override
    public EmpresaDTO update(Long aLong, EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresa1 = empresaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la empresa"));
            empresa1.setNombre(empresaDTO.getNombre());
            empresa1.setDireccion(empresaDTO.getDireccion());
            empresa1.setRuc(empresaDTO.getRuc());
            return empresaMappers.toDTO(empresaRepository.save(empresa1));
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Erro al actualizar empresa: "+e);
        }
    }

    @Override
    public EmpresaDTO findById(Long aLong) throws ServiceException {
        try {
            Empresa empresa1 = empresaRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe la empresa"));
            return empresaMappers.toDTO(empresa1);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Erro al leer la empresa con id: "+ aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if (!empresaRepository.findById(aLong).isPresent()) {
                throw new ServiceException("No existe la empresa");
            }
            empresaRepository.deleteById(aLong);
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Erro al eliminar la empresa co id: "+aLong, e);
        }
    }

    @Override
    public List<EmpresaDTO> findAll() throws ServiceException {
        try {
            return empresaMappers.toDTOs(empresaRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        }catch (Exception e) {
            throw new ServiceException("Erro al listar las empresas "+ e);
        }
    }
}
