package ahorcado.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Partida {

	private static final ArrayList<String> PALABRAS_CPU = new ArrayList<>(
			Arrays.asList("JAVA", "CALIDAD", "MEDICION", "PROCESO", "AUTOMATA", "HILOS", "RECURSOS", "SOFTWARE"));
	private String palabraSolucion;
	private ArrayList<Character> estadoSolucion;

	public Partida() {
		Random rand = new Random();
		this.palabraSolucion = PALABRAS_CPU.get(rand.nextInt(PALABRAS_CPU.size()));
		ocultarPalabra();
	}

	private void ocultarPalabra() {
		this.estadoSolucion = new ArrayList<>();
		for (int i = 0; i < palabraSolucion.length(); i++) {
			this.estadoSolucion.add('_');
		}
	}

	public String getPalabraOculta() {
		StringBuilder sb = new StringBuilder();
		for (char c : estadoSolucion) {
			sb.append(c).append(' ');
		}
		return sb.toString().trim();
	}

	public String getPalabraSecreta() {
		return palabraSolucion;
	}

}
