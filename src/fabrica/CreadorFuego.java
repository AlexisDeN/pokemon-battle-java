package fabrica;

import modelo.PokemonFuego;
import modelo.PokemonInterface;

public class CreadorFuego extends CreadorPokemon {

    @Override
    public PokemonInterface crearPokemon(String nombre) {
        return new PokemonFuego(nombre);
    }
}
