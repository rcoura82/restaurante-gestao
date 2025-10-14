package com.restaurantegestao.infrastructure.adapter.persistence;

import java.util.List;

import com.restaurantegestao.domain.model.Usuario;

public interface CustomUsuarioRepository {
    List<Usuario> buscarUsuariosPorNome(String nome);
}