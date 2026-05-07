package com.PabloGamero.Pokedex.service.impl;

import com.PabloGamero.Pokedex.model.Objeto;
import com.PabloGamero.Pokedex.repository.ObjetoRepository;
import com.PabloGamero.Pokedex.service.ObjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ObjetoServiceImpl implements ObjetoService {

    @Autowired
    private ObjetoRepository objetoRepository;

    @Override
    public List<Objeto> findAll() {
        return objetoRepository.findAll();
    }

    @Override
    public Optional<Objeto> findById(Long id) {
        return objetoRepository.findById(id);
    }

    @Override
    public Objeto save(Objeto objeto) {
        return objetoRepository.save(objeto);
    }

    @Override
    public Objeto update(Long id, Objeto objeto) {
        if (objetoRepository.existsById(id)) {
            objeto.setId(id);
            return objetoRepository.save(objeto);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        objetoRepository.deleteById(id);
    }
}
