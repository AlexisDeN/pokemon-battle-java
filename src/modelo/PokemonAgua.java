package modelo;

public class PokemonAgua extends Pokemon {

    private static final double BONUS_TIPO = 1.5;

    public PokemonAgua(String nombre) {
        super(nombre, "Agua");
    }

    @Override
    public void atacar(PokemonInterface objetivo) {
        double mult = objetivo.getTipo().equals("Fuego") ? BONUS_TIPO : 1.0;
        int danioFinal = (int)(this.ataque * mult);
        System.out.printf("  %s usa Pistola Agua%s!%n",
                nombre, mult > 1.0 ? " [Es muy eficaz!]" : "");
        objetivo.recibirDanio(danioFinal);
    }
}
