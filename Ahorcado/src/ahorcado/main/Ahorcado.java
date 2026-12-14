package ahorcado.main;

public class Ahorcado {
	
	private static final String[] ESTADOS = {
			"  +---+\n" +
			"  |   |\n" +
			"      |\n" +
			"      |\n" +
			"      |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			"      |\n" +
			"      |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			"  |   |\n" +
			"      |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			" /|   |\n" +
			"      |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			" /|\\  |\n" +
			"      |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			" /|\\  |\n" +
			" /    |\n" +
			"      |\n" +
			"=========",

			"  +---+\n" +
			"  |   |\n" +
			"  O   |\n" +
			" /|\\  |\n" +
			" / \\  |\n" +
			"      |\n" +
			"========="
		};

		public static void dibujar(int fallos) {
			int indice = Math.max(0, Math.min(fallos, ESTADOS.length - 1));
			System.out.println(ESTADOS[indice]);
		}
		
}
