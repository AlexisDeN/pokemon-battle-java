package inventario;

import modelo.Pokemon;
import modelo.PokemonInterface;

public class Objeto {

    private final String nombre;
    private final int efecto;

    public Objeto(String nombre, int efecto) {
        this.nombre = nombre;
        this.efecto = efecto;
    }

    public void aplicarEfecto(PokemonInterface objetivo) {
        if (objetivo instanceof Pokemon pokemon) {
            int antes = pokemon.getPuntosVida();
            pokemon.setPuntosVida(antes + efecto);
            System.out.printf("  Se uso %s en %s. HP: +%d (actual: %d)%n",
                    nombre, pokemon.getNombre(), efecto, pokemon.getPuntosVida());
        }
    }

    public String getNombre() { return nombre; }
    public int getEfecto()    { return efecto; }

    @Override
    public String toString() {
        return nombre + " (restaura " + efecto + " HP)";
    }
}
