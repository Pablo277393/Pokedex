package com.PabloGamero.Pokedex.service.impl;

import com.PabloGamero.Pokedex.model.Ataque;
import com.PabloGamero.Pokedex.repository.AtaqueRepository;
import com.PabloGamero.Pokedex.service.AtaqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AtaqueServiceImpl implements AtaqueService {

    @Autowired
    private AtaqueRepository ataqueRepository;

    @Override
    public List<Ataque> findAll() {
        return ataqueRepository.findAll();
    }

    @Override
    public Optional<Ataque> findById(Long id) {
        return ataqueRepository.findById(id);
    }

    @Override
    public Ataque save(Ataque ataque) {
        return ataqueRepository.save(ataque);
    }

    @Override
    public Ataque update(Long id, Ataque ataque) {
        if (ataqueRepository.existsById(id)) {
            ataque.setId(id);
            return ataqueRepository.save(ataque);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        ataqueRepository.deleteById(id);
    }
}
