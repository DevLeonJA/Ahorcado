package ahorcado.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Partida {

	private static final ArrayList<String> PALABRAS_CPU = new ArrayList<>(
			Arrays.asList("JAVA", "CALIDAD", "MEDICION", "PROCESO", "AUTOMATA", "HILOS", "RECURSOS", "SOFTWARE"));
	private String palabraSolucion;
	private ArrayList<Character> estadoSolucion;
	private int fallos;
	private static final int MAX_FALLOS = 6;
	private ArrayList<Character> letrasUsadas;

	public Partida() {
		Random rand = new Random();
		this.palabraSolucion = PALABRAS_CPU.get(rand.nextInt(PALABRAS_CPU.size()));
		ocultarPalabra();
		this.fallos = 0;
		this.letrasUsadas = new ArrayList<>();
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

	public boolean comprobarLetra(char letra) {
		letra = Character.toUpperCase(letra);
		if (!letrasUsadas.contains(letra)) {
			letrasUsadas.add(letra);
		}
		char letraMayus = Character.toUpperCase(letra);
		boolean acierto = false;

		for (int i = 0; i < palabraSolucion.length(); i++) {
			if (palabraSolucion.charAt(i) == letraMayus) {
				estadoSolucion.set(i, letraMayus);
				acierto = true;
			}
		}
		if (!acierto) {
			fallos++;
		}
		return acierto;
	}

	public int getFallos() {
		return fallos;
	}

	public boolean haGanado() {
		return !estadoSolucion.contains('_');
	}

	public boolean estaTerminada() {
		return fallos >= MAX_FALLOS || haGanado();
	}
	
	public void setPalabraSolucion(String palabra) {
		this.palabraSolucion = palabra;
	    this.fallos = 0;
	    this.estadoSolucion.clear();
	    ocultarPalabra();
	    this.letrasUsadas.clear();
	}
	
	public boolean letraUsada(char letra) {
		return letrasUsadas.contains(Character.toUpperCase(letra));
	}
	
}
