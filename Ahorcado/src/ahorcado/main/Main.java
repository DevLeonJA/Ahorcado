package ahorcado.main;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("AHORCADO (v1.0)");
		Partida partida = new Partida();
		

		while (partida.getFallos()<6) {
			System.out.println("\nPalabra: " + partida.getPalabraOculta());
			char letra = ' ';
			boolean entradaValida = false;
			Ahorcado.dibujar(partida.getFallos());

			do {
				System.out.print("Introduce una letra: ");
				String entrada = scanner.nextLine().trim();
				letra = entrada.charAt(0);
				if (entrada.length() == 1 && Character.isLetter(letra)) {
					entradaValida = true;
				} else {
					System.out.println("Letra introducida no válida, introduzca solo una letra del abecedario (A-Z)");
				}
			} while (!entradaValida);

			if (partida.comprobarLetra(letra)) {
				System.out.println("¡Letra acertada!");
			} else {
				System.out.println("Oh, fallaste la letra no está en la palabra.");
			}
		}
	}

}