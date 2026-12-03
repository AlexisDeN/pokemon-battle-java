package main;

import batalla.Batalla;
import fabrica.CreadorAgua;
import fabrica.CreadorFuego;
import fabrica.CreadorPokemon;
import java.util.Scanner;
import modelo.Entrenador;
import modelo.PokemonInterface;

public class Main {

    private static Entrenador entrenador1 = null;
    private static Entrenador entrenador2 = null;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("  SISTEMA DE GESTION POKEMON v1.0  ");
        System.out.println("=====================================");

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero();
            System.out.println();
            switch (opcion) {
                case 1  -> crearEntrenador(1);
                case 2  -> crearEntrenador(2);
                case 3  -> crearPokemon();
                case 4  -> mostrarEquipos();
                case 5  -> iniciarBatalla();
                case 0  -> {
                    continuar = false;
                    System.out.println("Hasta pronto!");
                }
                default -> System.out.println("  Opcion invalida.\n");
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("-----------------------------");
        System.out.printf("[1] Crear Entrenador 1  %s%n", entrenador1 != null ? "(listo)" : "");
        System.out.printf("[2] Crear Entrenador 2  %s%n", entrenador2 != null ? "(listo)" : "");
        System.out.println("[3] Crear Pokemon");
        System.out.println("[4] Ver Equipos");
        System.out.println("[5] Iniciar Batalla");
        System.out.println("[0] Salir");
        System.out.print("Opcion: ");
    }

    private static void crearEntrenador(int numero) {
        System.out.print("Nombre del Entrenador " + numero + ": ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isBlank()) {
            System.out.println("  El nombre no puede estar vacio.\n");
            return;
        }

        if (numero == 1) {
            entrenador1 = new Entrenador(nombre);
        } else {
            entrenador2 = new Entrenador(nombre);
        }

        System.out.println("  Entrenador " + numero + " creado: " + nombre + "\n");
    }

    private static void crearPokemon() {
        if (entrenador1 == null || entrenador2 == null) {
            System.out.println("  Debe crear ambos entrenadores primero.\n");
            return;
        }

        System.out.printf("  Para que entrenador? [1] %s  [2] %s%n",
                entrenador1.getNombre(), entrenador2.getNombre());
        System.out.print("  Opcion: ");
        int numEnt = leerEntero();

        if (numEnt != 1 && numEnt != 2) {
            System.out.println("  Opcion invalida.\n");
            return;
        }

        Entrenador destino = (numEnt == 1) ? entrenador1 : entrenador2;

        System.out.print("  Cuantos Pokemon desea crear?: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("  La cantidad debe ser mayor que cero.\n");
            return;
        }

        for (int i = 1; i <= cantidad; i++) {
            System.out.printf("%n  Pokemon %d de %d%n", i, cantidad);

            System.out.print("  Nombre del Pokemon: ");
            String nombre = scanner.nextLine().trim();

            if (nombre.isBlank()) {
                System.out.println("  El nombre no puede estar vacio. Se omite este Pokemon.");
                continue;
            }

            System.out.println("  Tipo: [1] Agua   [2] Fuego");
            System.out.print("  Opcion: ");
            int tipo = leerEntero();

            CreadorPokemon creador;
            switch (tipo) {
                case 1 -> creador = new CreadorAgua();
                case 2 -> creador = new CreadorFuego();
                default -> {
                    System.out.println("  Tipo invalido. Se omite este Pokemon.");
                    continue;
                }
            }

            PokemonInterface nuevoPokemon = creador.fabricar(nombre);
            destino.agregarAlEquipo(nuevoPokemon);
        }

        System.out.println(); 
        System.out.println();
    }

    private static void mostrarEquipos() {
        System.out.println();

        if (entrenador1 != null) {
            entrenador1.mostrarEquipo();
        } else {
            System.out.println("(Entrenador 1 no creado)");
        }

        System.out.println();

        if (entrenador2 != null) {
            entrenador2.mostrarEquipo();
        } else {
            System.out.println("(Entrenador 2 no creado)");
        }

        System.out.println();
    }

    private static void iniciarBatalla() {
        if (entrenador1 == null || entrenador2 == null) {
            System.out.println("  Debe crear ambos entrenadores.\n");
            return;
        }

        if (entrenador1.getPokemonActivo() == null || entrenador2.getPokemonActivo() == null) {
            System.out.println("  Ambos entrenadores necesitan al menos un Pokemon.\n");
            return;
        }

        new Batalla(entrenador1, entrenador2).iniciarBatalla(scanner);
        System.out.println();
    }

    private static int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
