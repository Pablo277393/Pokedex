package com.PabloGamero.Pokedex.controller;

import com.PabloGamero.Pokedex.model.Ataque;
import com.PabloGamero.Pokedex.service.AtaqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ataque")
public class AtaqueController {

    @Autowired
    private AtaqueService ataqueService;

    @GetMapping
    public List<Ataque> getAll() {
        return ataqueService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ataque> getById(@PathVariable Long id) {
        return ataqueService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Ataque create(@Valid @RequestBody Ataque ataque) {
        return ataqueService.save(ataque);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ataque> update(@PathVariable Long id, @Valid @RequestBody Ataque ataque) {
        Ataque updated = ataqueService.update(id, ataque);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ataqueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
