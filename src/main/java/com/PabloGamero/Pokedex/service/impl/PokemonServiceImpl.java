package com.PabloGamero.Pokedex.service.impl;

import com.PabloGamero.Pokedex.model.Pokemon;
import com.PabloGamero.Pokedex.repository.PokemonRepository;
import com.PabloGamero.Pokedex.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonServiceImpl implements PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Override
    public List<Pokemon> findAll() {
        return pokemonRepository.findAll();
    }

    @Override
    public Optional<Pokemon> findById(Long id) {
        return pokemonRepository.findById(id);
    }

    @Override
    public Pokemon save(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    @Override
    public Pokemon update(Long id, Pokemon pokemon) {
        if (pokemonRepository.existsById(id)) {
            pokemon.setId(id);
            return pokemonRepository.save(pokemon);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        pokemonRepository.deleteById(id);
    }
}
