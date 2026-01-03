package com.api.carros.entities.dtos;

import com.api.carros.entities.enums.CarroStatus;

import java.math.BigDecimal;
import java.util.UUID;

public class CarroResponseDTO {

    private UUID id;
    private String modelo;
    private String marca;
    private Integer ano;
    private String cor;
    private Integer quilometragem;
    private String placa;
    private BigDecimal preco;
    private CarroStatus carroStatus;

    public CarroResponseDTO() {
    }

    public CarroResponseDTO(UUID id, String modelo, String marca, Integer ano, String cor, Integer quilometragem, String placa, BigDecimal preco, CarroStatus carroStatus) {
        this.id = id;
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.cor = cor;
        this.quilometragem = quilometragem;
        this.placa = placa;
        this.preco = preco;
        this.carroStatus = carroStatus;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Integer getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(Integer quilometragem) {
        this.quilometragem = quilometragem;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public CarroStatus getCarroStatus() {
        return carroStatus;
    }

    public void setCarroStatus(CarroStatus carroStatus) {
        this.carroStatus = carroStatus;
    }
}
