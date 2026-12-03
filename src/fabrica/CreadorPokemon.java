package fabrica;

import modelo.PokemonInterface;

public abstract class CreadorPokemon {

    public abstract PokemonInterface crearPokemon(String nombre);

    public PokemonInterface fabricar(String nombre) {
        PokemonInterface pokemon = crearPokemon(nombre);
        System.out.printf("  Pokemon creado: %s (Tipo: %s)%n",
                pokemon.getNombre(), pokemon.getTipo());
        return pokemon;
    }
}
