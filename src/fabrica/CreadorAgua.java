package fabrica;

import modelo.PokemonAgua;
import modelo.PokemonInterface;

public class CreadorAgua extends CreadorPokemon {

    @Override
    public PokemonInterface crearPokemon(String nombre) {
        return new PokemonAgua(nombre);
    }
}
