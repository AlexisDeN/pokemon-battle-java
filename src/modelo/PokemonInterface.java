package modelo;

public interface PokemonInterface {
    String getNombre();
    String getTipo();
    int getPuntosVida();
    int getAtaque();
    int getDefensa();
    boolean estaDebilitado();
    void atacar(PokemonInterface objetivo);
    void recibirDanio(int danio);
}
