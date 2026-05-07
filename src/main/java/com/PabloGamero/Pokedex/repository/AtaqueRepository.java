package com.PabloGamero.Pokedex.repository;

import com.PabloGamero.Pokedex.model.Ataque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtaqueRepository extends JpaRepository<Ataque, Long> {
}
