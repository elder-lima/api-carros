package com.api.carros.services;

import com.api.carros.entities.Carro;
import com.api.carros.entities.dtos.CarroRequestDTO;
import com.api.carros.entities.dtos.CarroResponseDTO;
import com.api.carros.repositories.CarroRepository;
import com.api.carros.services.exceptions.ConflictException;
import com.api.carros.services.exceptions.DatabaseException;
import com.api.carros.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CarroService {

    @Autowired
    private CarroRepository repository;

    @Transactional(readOnly = true) // transação somente leitura
    public List<CarroResponseDTO> findAll() {
        return repository.findAll().stream().map(obj -> {
            CarroResponseDTO dtoSaida = new CarroResponseDTO();
            BeanUtils.copyProperties(obj, dtoSaida);
            return dtoSaida;
        }).toList();
    }

    @Transactional(readOnly = true)
    public CarroResponseDTO findById(UUID id) {
        Carro carro = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
        CarroResponseDTO dto = new CarroResponseDTO();
        BeanUtils.copyProperties(carro, dto);
        return dto;
    }

    @Transactional // transação normal
    public CarroResponseDTO insert(CarroRequestDTO obj) {
        if (repository.existsByPlaca(obj.placa())) {
            throw new ConflictException("Placa já cadastrada");
        }
        try {
            Carro carro = new Carro();
            BeanUtils.copyProperties(obj, carro);

            Carro carroSalvo = repository.save(carro);

            CarroResponseDTO dto = new CarroResponseDTO();
            BeanUtils.copyProperties(carroSalvo, dto);
            return dto;

        }catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    @Transactional
    public CarroResponseDTO update(UUID id, CarroRequestDTO obj) {
        try {
            Carro carro = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
            BeanUtils.copyProperties(obj, carro, "id");

            Carro carroAtualizado = repository.save(carro);

            CarroResponseDTO dto = new CarroResponseDTO();
            BeanUtils.copyProperties(carroAtualizado, dto);

            return dto;
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    @Transactional
    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }
    }
}
