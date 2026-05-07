package com.PabloGamero.Pokedex.service;

import com.PabloGamero.Pokedex.model.Objeto;
import java.util.List;
import java.util.Optional;

public interface ObjetoService {
    List<Objeto> findAll();

    Optional<Objeto> findById(Long id);

    Objeto save(Objeto objeto);

    Objeto update(Long id, Objeto objeto);

    void delete(Long id);
}
