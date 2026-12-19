package carte;

import java.util.List;

import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class OratriceMecaniquedAnalyseCardinale extends Carta{
//Questa doveva essere un Easter egg che permetteva di terminare una partita indipendentemente dallo stato di essa. 
//Adesso mantiene l'effetto ma viene pescata anche a fine corsa e calcola i punteggi dei gicatori.
	
	public OratriceMecaniquedAnalyseCardinale(Integer id, String nome, Livello livello,
			int ggVolo, int merce, int equipaggio, int credito) {
		super(id, NomeSpeciale.FINE , nome, livello, ggVolo, merce, equipaggio, credito);
	}
	
	@Override
	public void attivaCarta(Gioco flotta) { 
		System.out.println("\nÈ tempo di giudicare il tuo viaggio, abbi fede nel tuo viaggio e sarai giustamente giustiziato!");
		List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
		if (ordinate.isEmpty()) return;

		int moltiplicatore = (flotta.getLivello() != null) ? flotta.getLivello().getLivello() : 1;
		for (int i = 0; i < ordinate.size(); i++) {
			Nave nave = ordinate.get(i);
			int premioOrdine = Math.max(0, (4 - i) * moltiplicatore);
			int punteggioMerci = nave.calcolaPunteggio();
			int totale = punteggioMerci + premioOrdine + nave.getCreditoVolo();
			System.out.println("\nLa nave del giocatore " + nave.getColor() + " ha guadagnato " + totale
					+ " crediti (merci: " + punteggioMerci + ", arrivo: " + premioOrdine
					+ ", crediti di volo: " + nave.getCreditoVolo() + ")");
		}
		String ultimo = ordinate.get(ordinate.size() - 1).getColor();
		System.out.println("\nAvete raggiunto tutti l'obiettivo: fare soldi! E ne avete fatti. A chi importa se\r\n"
				+ "qualche pagliaccio ne ha fatti di più? Anche se devo dire che il giocatore " + ultimo
				+ " in fondo alla classifica mi ha deluso.\n" );
	}

}
