package ahorcado.main;

public class Jugador {
	private int id;
	private int victorias;
	private static int contador=0;
	
	public Jugador() {
		this.id = ++contador;
		this.victorias=0;
	}
	
	public int getId() {
		return this.id;
	}
	
	public int getVictorias() {
		return this.victorias;
	}
	
	public void sumarVictorias() {
		this.victorias++;
	}
}
