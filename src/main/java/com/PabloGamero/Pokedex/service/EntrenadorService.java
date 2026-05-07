package com.PabloGamero.Pokedex.service;

import com.PabloGamero.Pokedex.model.Entrenador;
import java.util.List;
import java.util.Optional;

public interface EntrenadorService {
    List<Entrenador> findAll();

    Optional<Entrenador> findById(Long id);

    Entrenador save(Entrenador entrenador);

    Entrenador update(Long id, Entrenador entrenador);

    void delete(Long id);
}
