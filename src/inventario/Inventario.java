package inventario;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private final List<Objeto> listaObjetos;

    public Inventario() {
        this.listaObjetos = new ArrayList<>();
    }

    public void agregarObjeto(Objeto objeto) {
        listaObjetos.add(objeto);
    }

    public Objeto usarObjeto(int indice) {
        if (indice < 0 || indice >= listaObjetos.size()) {
            System.out.println("  Indice invalido.");
            return null;
        }
        return listaObjetos.remove(indice);
    }

    public void mostrarInventario() {
        if (listaObjetos.isEmpty()) {
            System.out.println("  (inventario vacio)");
            return;
        }
        for (int i = 0; i < listaObjetos.size(); i++) {
            System.out.printf("  [%d] %s%n", i + 1, listaObjetos.get(i));
        }
    }

    public boolean estaVacio()  { return listaObjetos.isEmpty(); }
    public int getCantidad()    { return listaObjetos.size(); }
}
