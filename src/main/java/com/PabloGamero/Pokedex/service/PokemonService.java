package com.PabloGamero.Pokedex.service;

import com.PabloGamero.Pokedex.model.Pokemon;
import java.util.List;
import java.util.Optional;

public interface PokemonService {
    List<Pokemon> findAll();

    Optional<Pokemon> findById(Long id);

    Pokemon save(Pokemon pokemon);

    Pokemon update(Long id, Pokemon pokemon);

    void delete(Long id);
}
