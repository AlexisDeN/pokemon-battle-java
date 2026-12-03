package modelo;

public class PokemonFuego extends Pokemon {

    public PokemonFuego(String nombre) {
        super(nombre, "Fuego");
    }

    @Override
    public void atacar(PokemonInterface objetivo) {
        System.out.printf("  %s usa Lanzallamas!%n", nombre);
        objetivo.recibirDanio(this.ataque);
    }
}
