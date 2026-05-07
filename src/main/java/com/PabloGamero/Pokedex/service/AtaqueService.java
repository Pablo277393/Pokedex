package com.PabloGamero.Pokedex.service;

import com.PabloGamero.Pokedex.model.Ataque;
import java.util.List;
import java.util.Optional;

public interface AtaqueService {
    List<Ataque> findAll();

    Optional<Ataque> findById(Long id);

    Ataque save(Ataque ataque);

    Ataque update(Long id, Ataque ataque);

    void delete(Long id);
}
