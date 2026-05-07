package com.PabloGamero.Pokedex.controller;

import com.PabloGamero.Pokedex.model.Objeto;
import com.PabloGamero.Pokedex.service.ObjetoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/objeto")
public class ObjetoController {

    @Autowired
    private ObjetoService objetoService;

    @GetMapping
    public List<Objeto> getAll() {
        return objetoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Objeto> getById(@PathVariable Long id) {
        return objetoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Objeto create(@Valid @RequestBody Objeto objeto) {
        return objetoService.save(objeto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Objeto> update(@PathVariable Long id, @Valid @RequestBody Objeto objeto) {
        Objeto updated = objetoService.update(id, objeto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        objetoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
