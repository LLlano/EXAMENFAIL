package com.upeu.examen.service.impl;

import com.upeu.examen.controller.exceptions.ResourceNotFoundException;
import com.upeu.examen.controller.exceptions.ResourceValidationException;
import com.upeu.examen.dto.AlquilerDTO;
import com.upeu.examen.dto.DetalleAlquilerDTO;
import com.upeu.examen.entity.Alquiler;
import com.upeu.examen.entity.DetalleAlquiler;
import com.upeu.examen.entity.Empresa;
import com.upeu.examen.entity.Equipo;
import com.upeu.examen.mappers.AlquilerMapper;
import com.upeu.examen.repository.AlquilerRepository;
import com.upeu.examen.repository.EmpresaRepository;
import com.upeu.examen.repository.EquipoRepository;
import com.upeu.examen.service.service.AlquilerService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlquilerServiceImpl implements AlquilerService {

    private final AlquilerRepository alquilerRepository;
    private final AlquilerMapper alquilerMapper;
    private final EmpresaRepository empresaRepository;
    private final EquipoRepository equipoRepository;

    public AlquilerServiceImpl(
            AlquilerRepository alquilerRepository,
            AlquilerMapper alquilerMapper,
            EmpresaRepository empresaRepository,
            EquipoRepository equipoRepository
    ) {
        this.alquilerRepository = alquilerRepository;
        this.alquilerMapper = alquilerMapper;
        this.empresaRepository = empresaRepository;
        this.equipoRepository = equipoRepository;
    }

    // =====================================================
    // CREATE
    // =====================================================
    @Transactional
    @Override
    public AlquilerDTO create(AlquilerDTO alquilerDTO) throws ServiceException {
        if (alquilerDTO == null) {
            throw new IllegalArgumentException("El alquiler no puede ser nulo");
        }

        Empresa empresa = empresaRepository.findById(alquilerDTO.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empresa no encontrada con ID: " + alquilerDTO.getEmpresaId()));

        if (alquilerDTO.getDetalleAlquilers() == null || alquilerDTO.getDetalleAlquilers().isEmpty()) {
            throw new ResourceValidationException("El alquiler debe tener al menos un detalle");
        }

        Alquiler alquiler = new Alquiler();
        alquiler.setFechaSalida(alquilerDTO.getFechaSalida() != null ? alquilerDTO.getFechaSalida() : LocalDate.now());
        alquiler.setFechaEntrada(alquilerDTO.getFechaEntrada());
        alquiler.setObservacion(alquilerDTO.getObservacion());
        alquiler.setEmpresa(empresa);

        List<DetalleAlquiler> detalles = new ArrayList<>();
        for (DetalleAlquilerDTO d : alquilerDTO.getDetalleAlquilers()) {
            if (d.getPrecio() == null || d.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ResourceValidationException("El precio debe ser mayor que 0");
            }

            Equipo equipo = equipoRepository.findById(d.getEquiposId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Equipo no encontrado con ID: " + d.getEquiposId()));

            DetalleAlquiler detalle = new DetalleAlquiler();
            detalle.setAlquiler(alquiler);
            detalle.setEquipo(equipo);
            detalle.setCantidad(d.getCantidad());
            detalle.setPrecio(d.getPrecio());
            detalles.add(detalle);
        }

        alquiler.setDetallesAlquiler(detalles);
        Alquiler guardada = alquilerRepository.save(alquiler);

        return alquilerMapper.toDTO(guardada);
    }

    // =====================================================
    // UPDATE
    // =====================================================
    @Transactional
    @Override
    public AlquilerDTO update(Long id, AlquilerDTO alquilerDTO) throws ServiceException {
        if (id == null || alquilerDTO == null) {
            throw new IllegalArgumentException("El ID y el alquiler no pueden ser nulos");
        }

        Alquiler alquilerExistente = alquilerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Alquiler no encontrado con ID: " + id));

        Empresa empresa = empresaRepository.findById(alquilerDTO.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empresa no encontrada con ID: " + alquilerDTO.getEmpresaId()));

        if (alquilerDTO.getDetalleAlquilers() == null || alquilerDTO.getDetalleAlquilers().isEmpty()) {
            throw new ResourceValidationException("El alquiler debe tener al menos un detalle");
        }

        // ✅ Actualiza campos principales
        alquilerExistente.setFechaSalida(alquilerDTO.getFechaSalida() != null
                ? alquilerDTO.getFechaSalida()
                : alquilerExistente.getFechaSalida());
        alquilerExistente.setFechaEntrada(alquilerDTO.getFechaEntrada() != null
                ? alquilerDTO.getFechaEntrada()
                : alquilerExistente.getFechaEntrada());
        alquilerExistente.setObservacion(alquilerDTO.getObservacion());
        alquilerExistente.setEmpresa(empresa);

        // ✅ Mantiene la misma instancia de lista (para evitar error con orphanRemoval)
        alquilerExistente.getDetallesAlquiler().clear();

        for (DetalleAlquilerDTO d : alquilerDTO.getDetalleAlquilers()) {
            if (d.getPrecio() == null || d.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ResourceValidationException("El precio debe ser mayor que 0");
            }

            Equipo equipo = equipoRepository.findById(d.getEquiposId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Equipo no encontrado con ID: " + d.getEquiposId()));

            DetalleAlquiler detalle = new DetalleAlquiler();
            detalle.setAlquiler(alquilerExistente);
            detalle.setEquipo(equipo);
            detalle.setPrecio(d.getPrecio());
            detalle.setCantidad(d.getCantidad());
            alquilerExistente.getDetallesAlquiler().add(detalle);
        }

        Alquiler actualizada = alquilerRepository.save(alquilerExistente);
        return alquilerMapper.toDTO(actualizada);
    }

    // =====================================================
    // FIND BY ID
    // =====================================================
    @Transactional(readOnly = true)
    @Override
    public AlquilerDTO findById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        Alquiler alquiler = alquilerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Alquiler no encontrado con ID: " + id));

        return alquilerMapper.toDTO(alquiler);
    }

    // =====================================================
    // DELETE
    // =====================================================
    @Transactional
    @Override
    public void deleteById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        if (!alquilerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Alquiler no encontrado con ID: " + id);
        }

        try {
            alquilerRepository.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("No se puede eliminar el alquiler porque tiene detalles asociados", ex);
        }
    }

    // =====================================================
    // FIND ALL
    // =====================================================
    @Transactional(readOnly = true)
    @Override
    public List<AlquilerDTO> findAll() throws ServiceException {
        List<Alquiler> alquilers = alquilerRepository.findAll();
        return alquilers.stream()
                .map(alquilerMapper::toDTO)
                .toList();
    }
}
