package com.api.carros.controller;

import com.api.carros.entities.dtos.CarroRequestDTO;
import com.api.carros.entities.dtos.CarroResponseDTO;
import com.api.carros.services.CarroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/carros")
public class CarroController {

    @Autowired
    private CarroService service;

    @GetMapping
    public ResponseEntity<List<CarroResponseDTO>> findAll() {
        List<CarroResponseDTO> obj = service.findAll();
        return ResponseEntity.ok().body(obj);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarroResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<CarroResponseDTO> insert(@RequestBody @Valid CarroRequestDTO carro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.insert(carro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarroResponseDTO> update(@PathVariable UUID id, @RequestBody @Valid CarroRequestDTO obj) {
        CarroResponseDTO response = service.update(id, obj);
        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
