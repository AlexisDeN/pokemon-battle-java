package modelo;

import inventario.Inventario;
import inventario.Objeto;
import java.util.ArrayList;
import java.util.List;

public class Entrenador {

    private final String nombre;
    private final List<PokemonInterface> equipoActivo;
    private final Inventario inventario;

    public Entrenador(String nombre) {
        this.nombre       = nombre;
        this.equipoActivo = new ArrayList<>();
        this.inventario   = new Inventario();
        inventario.agregarObjeto(new Objeto("Pocion", 20));
        inventario.agregarObjeto(new Objeto("Pocion", 20));
        inventario.agregarObjeto(new Objeto("Super Pocion", 50));
    }

    public void agregarAlEquipo(PokemonInterface pokemon) {
        equipoActivo.add(pokemon);
        System.out.printf("  %s fue agregado al equipo de %s.%n",
                pokemon.getNombre(), nombre);
    }

    public PokemonInterface getPokemonActivo() {
        return equipoActivo.isEmpty() ? null : equipoActivo.get(0);
    }

    public void usarObjeto(int indice) {
        if (inventario.estaVacio()) {
            System.out.println("  El inventario de " + nombre + " esta vacio.");
            return;
        }
        Objeto objeto = inventario.usarObjeto(indice);
        if (objeto != null && getPokemonActivo() != null) {
            objeto.aplicarEfecto(getPokemonActivo());
        }
    }

    public void mostrarEquipo() {
        System.out.println("Equipo de " + nombre + ":");
        if (equipoActivo.isEmpty()) {
            System.out.println("  (sin Pokemon)");
        } else {
            equipoActivo.forEach(p -> System.out.println("  " + p));
        }
    }

    public String getNombre()                           { return nombre; }
    public Inventario getInventario()                   { return inventario; }
    public List<PokemonInterface> getEquipoActivo()     { return equipoActivo; }
}
