package com.PabloGamero.Pokedex.service.impl;

import com.PabloGamero.Pokedex.model.Entrenador;
import com.PabloGamero.Pokedex.repository.EntrenadorRepository;
import com.PabloGamero.Pokedex.service.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorServiceImpl implements EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Override
    public List<Entrenador> findAll() {
        return entrenadorRepository.findAll();
    }

    @Override
    public Optional<Entrenador> findById(Long id) {
        return entrenadorRepository.findById(id);
    }

    @Override
    public Entrenador save(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    @Override
    public Entrenador update(Long id, Entrenador entrenador) {
        if (entrenadorRepository.existsById(id)) {
            entrenador.setId(id);
            return entrenadorRepository.save(entrenador);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        entrenadorRepository.deleteById(id);
    }
}
