package modelo;

import java.util.Random;

public abstract class Pokemon implements PokemonInterface {

    protected String nombre;
    protected String tipo;
    protected int nivel;
    protected int ataque;
    protected int defensa;
    protected int velocidad;
    protected int puntosVida;
    protected int experiencia;
    protected boolean estado;

    private static final Random random = new Random();

    public Pokemon(String nombre, String tipo) {
        this.nombre     = nombre;
        this.tipo       = tipo;
        this.nivel      = 1;
        this.ataque     = 40 + random.nextInt(41);   // 40-80
        this.defensa    = 20 + random.nextInt(31);   // 20-50
        this.velocidad  = 30 + random.nextInt(31);   // 30-60
        this.puntosVida = 80 + random.nextInt(41);   // 80-120
        this.experiencia = 0;
        this.estado     = false;
    }

    @Override
    public void recibirDanio(int danio) {
        int danioReal = Math.max(0, danio - this.defensa / 2);
        this.puntosVida = Math.max(0, this.puntosVida - danioReal);
        if (this.puntosVida == 0) this.estado = true;
        System.out.printf("  %s recibio %d de danio real. Vida restante: %d%n",
                nombre, danioReal, puntosVida);
    }

    public void setPuntosVida(int hp) {
        this.puntosVida = Math.max(0, hp);
        if (this.puntosVida == 0) this.estado = true;
    }

    public int getVelocidad() { return velocidad; }

    @Override public String getNombre()       { return nombre; }
    @Override public String getTipo()         { return tipo; }
    @Override public int getPuntosVida()      { return puntosVida; }
    @Override public int getAtaque()          { return ataque; }
    @Override public int getDefensa()         { return defensa; }
    @Override public boolean estaDebilitado() { return estado; }

    @Override
    public String toString() {
        return String.format("[%s | Tipo: %s | Nivel: %d | HP: %d | ATK: %d | DEF: %d]",
                nombre, tipo, nivel, puntosVida, ataque, defensa);
    }
}
