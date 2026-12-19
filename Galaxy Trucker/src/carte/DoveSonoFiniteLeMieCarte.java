package carte;

public class DoveSonoFiniteLeMieCarte extends RuntimeException {

	public DoveSonoFiniteLeMieCarte() {
		super();
	}

	public Carta getCartaEmergenza() {
		System.err.println("Il mazzo è terminato");
		return new OratriceMecaniquedAnalyseCardinale(151, "Oratrice Mecanique d'Analyse Cardinale", Livello.III , 0, 0, 0, 0);
	}
	
}
