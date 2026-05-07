package com.PabloGamero.Pokedex.repository;

import com.PabloGamero.Pokedex.model.Objeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObjetoRepository extends JpaRepository<Objeto, Long> {
}
