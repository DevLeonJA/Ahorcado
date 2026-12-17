package ahorcado.main;

import java.util.Scanner;

public class Main {

	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		int modo;
		do {
			modo = seleccionarModo();
			switch (modo) {
			case 1:
				jugarVSCPU();
				break;
			case 2:
				jugar1VS1(); // o el nombre sin número inicial que le pongas
				break;
			case 0:
				System.out.println("¡Gracias por jugar!");
				break;
			}
		} while (modo != 0);

		scanner.close();

	}

	private static int seleccionarModo() {
		while (true) {
			System.out.println("\n=== JUEGO DEL AHORCADO ===");
			System.out.println("1. Un jugador");
			System.out.println("2. Dos jugadores");
			System.out.println("0. Salir");
			System.out.print("Selecciona un modo: ");

			String entrada = scanner.nextLine().trim();

			try {
				int opcion = Integer.parseInt(entrada);
				if (opcion >= 0 && opcion <= 2) {
					return opcion;
				}
				System.out.println("Opción no válida. Elige 1, 2 o 0.");
			} catch (NumberFormatException e) {
				System.out.println("Por favor, introduce un número (1, 2 o 0).");
			}
		}
	}

	private static void jugar1VS1() {
		Jugador j1 = new Jugador();
		Jugador j2 = new Jugador();

		int ronda = 1;

		while (j1.getVictorias() < 3 && j2.getVictorias() < 3) {

			System.out.println("******************************************");
			System.out.println("RONDA " + ronda + " | Marcador: J" + j1.getId() + " [" + j1.getVictorias() + "] - J"
					+ j2.getId() + " [ " + j2.getVictorias() + " ]");
			System.out.println("******************************************");

			Partida p1 = new Partida();
			Partida p2 = new Partida();

			p1.setPalabraSolucion(pedirPalabraSecreta(j1));
			p2.setPalabraSolucion(pedirPalabraSecreta(j2));

			while (!p1.estaTerminada() && !p2.estaTerminada()) {
				System.out.println("\n--- Turno del jugador " + j2.getId() + " ---");
				Ahorcado.dibujar(p1.getFallos());
				System.out.println("Fallos: " + p1.getFallos() + "/6");
				System.out.println("Palabra: " + p1.getPalabraOculta());
				char letra1 = leerLetra();
				if (!p1.letraUsada(letra1)) {
					if (p1.comprobarLetra(letra1)) {
						System.out.println("¡Letra acertada!");
					} else {
						System.out.println("Oh, fallaste, la letra no está en la palabra.");
					}
				} else {
					System.out.println("Esa letra ya fue usada");
				}

				if (!p1.estaTerminada()) {
					System.out.println("\n--- Turno del jugador " + j1.getId() + " ---");
					Ahorcado.dibujar(p2.getFallos());
					System.out.println("Fallos: " + p2.getFallos() + "/6");
					System.out.println("Palabra: " + p2.getPalabraOculta());
					char letra2 = leerLetra();
					if (!p2.letraUsada(letra2)) {
						if (p2.comprobarLetra(letra2)) {
							System.out.println("¡Letra acertada!");
						} else {
							System.out.println("Oh, fallaste, la letra no está en la palabra.");
						}
					} else {
						System.out.println("Esa letra ya fue usada");
					}
				}
			}

			if (p1.haGanado()) {
				System.out.println("\n¡Jugador " + j2.getId() + " ha ganado! Adivinó: " + p1.getPalabraSecreta());
				j2.sumarVictorias();
			} else if (p1.estaTerminada()) {
				System.out.println("\n¡Jugador " + j2.getId() + " se quedó sin intentos! La palabra era: "
						+ p1.getPalabraSecreta());
				j1.sumarVictorias();
			} else if (p2.haGanado()) {
				System.out.println("\n¡Jugador " + j1.getId() + " ha ganado! Adivinó: " + p2.getPalabraSecreta());
				j1.sumarVictorias();
			} else {
				System.out.println("\n¡Jugador " + j1.getId() + " se quedó sin intentos! La palabra era: "
						+ p2.getPalabraSecreta());
				j2.sumarVictorias();
			}

			ronda++;
		}

		if (j1.getVictorias() == 3) {
			System.out.println("El ganador de todo el juego fue el jugador 1 :D");
		} else {
			System.out.println("El ganador de todo el juego fue el jugador 2 :D");
		}
	}

	private static void jugarVSCPU() {
		Partida partida = new Partida();
		while (!partida.estaTerminada()) {
			Ahorcado.dibujar(partida.getFallos());
			System.out.println("Fallos: " + partida.getFallos() + "/6");
			System.out.println("\nPalabra: " + partida.getPalabraOculta());
			char letra = leerLetra();
			if (!partida.letraUsada(letra)) {
				if (partida.comprobarLetra(letra)) {
					System.out.println("¡Letra acertada!");
				} else {
					System.out.println("Oh, fallaste la letra no está en la palabra.");
				}
			} else {
				System.out.println("Esta letra ya ha sido usada");
			}
		}
		Ahorcado.dibujar(partida.getFallos());
		if (partida.haGanado()) {
			System.out.println("\n¡GANADOR!:D. Has adivinado la palabra: " + partida.getPalabraSecreta());
		} else {
			System.out.println("\nOh, has perdido :(. Te has quedado sin intentos. La palabra era: "
					+ partida.getPalabraSecreta());
		}

	}

	private static char leerLetra() {
		char letra = ' ';
		boolean entradaValida = false;
		do {
			System.out.print("Introduce una letra: ");
			String entrada = scanner.nextLine().trim();
			if (entrada.length() == 1 && Character.isLetter(entrada.charAt(0))) {
				letra = entrada.charAt(0);
				entradaValida = true;
			} else {
				System.out.println("Letra introducida no válida, introduzca solo una letra del abecedario (A-Z)");
			}
		} while (!entradaValida);

		return letra;
	}

	private static String pedirPalabraSecreta(Jugador jugador) {
		java.io.Console consola = System.console();
		String palabra;

		do {
			if (consola != null) {
				char[] palabraOculta = consola
						.readPassword("Jugador " + jugador.getId() + ", escribe la palabra secreta: ");
				palabra = new String(palabraOculta).trim().toUpperCase();
			} else {
				System.out.print("Jugador " + jugador.getId() + ", introduce tu palabra: ");
				palabra = scanner.nextLine().trim().toUpperCase();
				for (int i = 0; i < 50; i++) {
					System.out.println();
				}
			}
		} while (palabra.isEmpty() || !palabra.matches("[A-ZÑ]+"));

		return palabra;
	}
}
