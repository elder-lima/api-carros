package com.api.carros.repositories;

import com.api.carros.entities.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CarroRepository extends JpaRepository<Carro, UUID> {

    boolean existsByPlaca(String placa);
}
