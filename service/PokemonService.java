package com.pokemon.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pokemon.entities.Pokemon;
import com.pokemon.repository.PokemonRepository;

@Service
public class PokemonService {

	
	private final PokemonRepository pokemonRepository;

	@Autowired
	public PokemonService (PokemonRepository pokemonRepository) {
		this.pokemonRepository = pokemonRepository;
	
	}
	public Pokemon buscaPokemonId(Long id) {
	    return pokemonRepository.findById(id).orElse(null);
	}
	
	public List<Pokemon> buscaTodosPokemon(){
		return pokemonRepository.findAll();
	}
	public Pokemon salvaPokemon (Pokemon pokemon) {
		return pokemonRepository.save(pokemon);
	}
	public Pokemon alterarPokemon (Long id, Pokemon alterarPokemon) {
		Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			alterarPokemon.setId(id);
			return pokemonRepository.save(alterarPokemon);
		}
		return null;
	}
	public boolean apagarPokemon(Long id) {
		Optional <Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			pokemonRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
