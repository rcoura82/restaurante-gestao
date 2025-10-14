package com.restaurantegestao.infrastructure.adapter.persistence;

import java.util.List;

import com.restaurantegestao.domain.model.Restaurante;

public interface CustomRestauranteRepository {
    List<Restaurante> buscarRestaurantesPorTipoCozinha(String tipoCozinha);
}