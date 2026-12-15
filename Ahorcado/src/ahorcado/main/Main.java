package ahorcado.main;

import java.util.Scanner;

public class Main {

	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("AHORCADO (v1.0)");
		jugarVSCPU();
		scanner.close();

	}

	private static void jugarVSCPU() {
		Partida partida = new Partida();
		while (!partida.estaTerminada()) {
			Ahorcado.dibujar(partida.getFallos());
			System.out.println("Fallos: " + partida.getFallos() + "/6");
			System.out.println("\nPalabra: " + partida.getPalabraOculta());
			char letra = leerLetra();
			if (partida.comprobarLetra(letra)) {
				System.out.println("¡Letra acertada!");
			} else {
				System.out.println("Oh, fallaste la letra no está en la palabra.");
			}
		}

		Ahorcado.dibujar(partida.getFallos());
		if (partida.haGanado()) {
			System.out.println("\n¡GANADOR!:D. Has adivinado la palabra: " + partida.getPalabraSecreta());
		} else {
			System.out.println(
					"\nOh, has perdido :(. Te has quedado sin intentos. La palabra era: " + partida.getPalabraSecreta());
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
}
