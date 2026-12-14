package ahorcado.main;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("AHORCADO(v1.0)");
		Partida partida = new Partida();
		System.out.println("Palabra: " + partida.getPalabraOculta());

		while (true) {

			boolean valido = false;
			char letra;
			do {

				System.out.println("\nPalabra: " + partida.getPalabraOculta());
				System.out.println("Introduce la letra a acertar: ");
				String letraLeida = scanner.nextLine().trim();
				letra = letraLeida.charAt(0);

				if (letraLeida.length() == 1 && Character.isLetter(letra)) {
					valido = true;
				} else {
					System.out.println("Porfavor introduzca solo un caracter valido del abecedario (A-Z)");
				}
			} while (!valido);
			
			if(partida.comprobarLetra(letra)) {
				System.out.println("Acertaste la letra!!");
			}else {
				System.out.println("Oh, fallaste");
			}
		}

	}

}
