package com.api.carros.config;

import com.api.carros.entities.Carro;
import com.api.carros.entities.enums.CarroStatus;
import com.api.carros.repositories.CarroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private CarroRepository repository;

    @Override
    public void run(String... args) throws Exception {

        Carro car1 = new Carro(null, "Civic", "Honda", 2025, "Branco", 500, "ABC1D23", BigDecimal.valueOf(80000), CarroStatus.ATIVO);
        Carro car2 = new Carro(null, "Corola", "Toyota", 2025, "Branco", 500, "ADC1D33", BigDecimal.valueOf(80000), CarroStatus.ATIVO);
        Carro car3 = new Carro(null, "320I", "BMW", 2025, "Branco", 500, "ASC1D75", BigDecimal.valueOf(100000), CarroStatus.ATIVO);

        repository.saveAll(Arrays.asList(car1, car2, car3));
    }
}
