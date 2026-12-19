package carte;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import componenti.Merce;
import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class StazioneAbbandonata extends Carta{
	
	private final List<Pianeta> casse;

	public StazioneAbbandonata(Integer id, String nome, Livello livello, int ggVolo, int merce,
			int equipaggio, int credito, List<Pianeta> casse) {
		super(id, NomeSpeciale.STAZIONE_ABBANDONATA, nome, livello, ggVolo, merce, equipaggio, credito);
		this.casse = casse;
	}

	@Override
	public String toString() {
		return super.toString() + " che ti fa guadagnare " + casse;
	}

	@Override
	public void attivaCarta(Gioco flotta) {
		List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
		Scanner scanner = flotta.getScanner();
		int equipaggioRichiesto = Math.abs(this.getEquipaggio());

		for (int i = 0; i < flotta.getNGiocatori(); i++) {
			Nave nave = ordinate.get(i);
			if (nave.getEquipaggioABordo() < equipaggioRichiesto) {
				System.out.println("Giocatore " + nave.getColor() + " non ha abbastanza equipaggio ("
						+ nave.getEquipaggioABordo() + "/" + equipaggioRichiesto + ") per la Stazione Abbandonata.");
				continue;
			}
			int scelta = -1;
			while (scelta != 0 && scelta != 1) {
				System.out.print("Giocatore " + nave.getColor() + ", vuoi attraccare alla Stazione Abbandonata ("
						+ casse + ") perdendo " + this.getGiorniVolo() + " giorni? (0=No, 1=Si): ");
				try {
					scelta = Integer.parseInt(scanner.nextLine().trim());
					if (scelta != 0 && scelta != 1) {
						System.out.println("Input non valido! Inserisci 0 o 1.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Input non valido! Inserisci 0 o 1.");
				}
			}
			if (scelta == 1) {
				if (casse != null) {
					for (Pianeta p : casse) {
						for (Map.Entry<Merce, Integer> entry : p.getMercexPianeta().entrySet()) {
							for (int q = 0; q < entry.getValue(); q++) {
								if (!nave.setStiva(entry.getKey())) break;
							}
						}
					}
				}
				nave.minusGiorniVolo(this.getGiorniVolo());
				break;
			}
		}
	}

}
