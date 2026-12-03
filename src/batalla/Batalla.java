package batalla;

import modelo.Entrenador;
import modelo.Pokemon;
import modelo.PokemonInterface;

import java.util.Scanner;

public class Batalla {

    private final Entrenador entrenador1;
    private final Entrenador entrenador2;
    private int turnoActual;

    public Batalla(Entrenador entrenador1, Entrenador entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
        this.turnoActual = 1;
    }

    public void iniciarBatalla(Scanner scanner) {
        PokemonInterface p1 = entrenador1.getPokemonActivo();
        PokemonInterface p2 = entrenador2.getPokemonActivo();

        if (p1 == null || p2 == null) {
            System.out.println("\n  Uno o ambos entrenadores no tienen Pokemon.");
            return;
        }

        System.out.println("\n=============================");
        System.out.println("     COMIENZA LA BATALLA!    ");
        System.out.println("=============================");
        System.out.printf("  %s (%s)  VS  %s (%s)%n%n",
                p1.getNombre(), p1.getTipo(),
                p2.getNombre(), p2.getTipo());

        turnoActual = determinarPrioridad() ? 1 : 2;

        while (!p1.estaDebilitado() && !p2.estaDebilitado()) {
            Entrenador atacante = turnoActual == 1 ? entrenador1 : entrenador2;
            Entrenador defensor  = turnoActual == 1 ? entrenador2 : entrenador1;
            ejecutarTurno(atacante, defensor, scanner);
            if (verificarVictoria()) break;
            turnoActual = turnoActual == 1 ? 2 : 1;
        }
    }

    private boolean determinarPrioridad() {
        PokemonInterface p1 = entrenador1.getPokemonActivo();
        PokemonInterface p2 = entrenador2.getPokemonActivo();
        int vel1 = (p1 instanceof Pokemon pk1) ? pk1.getVelocidad() : 0;
        int vel2 = (p2 instanceof Pokemon pk2) ? pk2.getVelocidad() : 0;
        if (vel1 >= vel2) {
            System.out.printf("  %s es mas rapido y atacara primero.%n", p1.getNombre());
            return true;
        } else {
            System.out.printf("  %s es mas rapido y atacara primero.%n", p2.getNombre());
            return false;
        }
    }

    private void ejecutarTurno(Entrenador atacante, Entrenador defensor, Scanner scanner) {
        PokemonInterface pkAtacante = atacante.getPokemonActivo();
        PokemonInterface pkDefensor  = defensor.getPokemonActivo();

        System.out.println("\n-----------------------------");
        System.out.printf("Turno de %s | %s HP:%d | %s HP:%d%n",
                atacante.getNombre(),
                pkAtacante.getNombre(), pkAtacante.getPuntosVida(),
                pkDefensor.getNombre(),  pkDefensor.getPuntosVida());
        System.out.println("  [1] Atacar");
        System.out.println("  [2] Usar objeto");
        System.out.print("  Opcion: ");

        int opcion = leerEntero(scanner);

        switch (opcion) {
            case 1 -> pkAtacante.atacar(pkDefensor);
            case 2 -> {
                if (atacante.getInventario().estaVacio()) {
                    System.out.println("  Sin objetos. Se ataca automaticamente.");
                    pkAtacante.atacar(pkDefensor);
                } else {
                    System.out.println("\n  Inventario de " + atacante.getNombre() + ":");
                    atacante.getInventario().mostrarInventario();
                    System.out.print("  Seleccione objeto: ");
                    int idx = leerEntero(scanner) - 1;
                    atacante.usarObjeto(idx);
                }
            }
            default -> {
                System.out.println("  Opcion invalida. Se ataca automaticamente.");
                pkAtacante.atacar(pkDefensor);
            }
        }
    }

    private boolean verificarVictoria() {
        PokemonInterface p1 = entrenador1.getPokemonActivo();
        PokemonInterface p2 = entrenador2.getPokemonActivo();
        if (p1.estaDebilitado()) {
            System.out.println("\n=============================");
            System.out.printf("  %s fue debilitado!%n", p1.getNombre());
            System.out.printf("  %s GANA LA BATALLA!%n", entrenador2.getNombre());
            System.out.println("=============================");
            return true;
        }
        if (p2.estaDebilitado()) {
            System.out.println("\n=============================");
            System.out.printf("  %s fue debilitado!%n", p2.getNombre());
            System.out.printf("  %s GANA LA BATALLA!%n", entrenador1.getNombre());
            System.out.println("=============================");
            return true;
        }
        return false;
    }

    private int leerEntero(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
