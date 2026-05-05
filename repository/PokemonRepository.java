package com.pokemon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pokemon.entities.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Long>{
	
}
