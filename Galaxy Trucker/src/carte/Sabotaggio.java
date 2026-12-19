package carte;

import java.util.List;
import java.util.Random;

import galaxyTrucker.Cella;
import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;
import galaxyTrucker.Posizione;

public class Sabotaggio extends Carta {

	private static final Random RAND = new Random();

	public Sabotaggio(Integer id, String nome, Livello livello, int ggVolo, int merce,
			int equipaggio, int credito) {
		super(id, NomeSpeciale.SABOTAGGIO, nome, livello, ggVolo, merce, equipaggio, credito);
	}
	
	@Override
	public String toString() {
		return super.toString();
	}

	@Override
	public void attivaCarta(Gioco flotta) { 
		List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
		if (ordinate.isEmpty()) return;
		int equipNave = Integer.MAX_VALUE;
		int naveBersaglio = 0;

		// Tra più navi in parità per minor equipaggio, resta selezionata quella più avanti (ordine di rotta)
		for (int i = 0; i < ordinate.size(); i++) {
			Nave n = ordinate.get(i);
			if (n.getEquipaggioABordo() < equipNave) {
				equipNave = n.getEquipaggioABordo();
				naveBersaglio = i;
			}
		}

		Nave bersaglio = ordinate.get(naveBersaglio);
		System.out.println("Player " + bersaglio.getColor()
				+ " sei sfortunato: la tua nave ha meno equipaggio e subisce un sabotaggio!");

		boolean colpito = false;
		for (int tentativo = 0; tentativo < 3; tentativo++) {
			int tiroColonna = RAND.nextInt(6) + 1 + RAND.nextInt(6) + 1 - 7 + bersaglio.getCentroCol();
			int tiroRiga = RAND.nextInt(6) + 1 + RAND.nextInt(6) + 1 - 7 + bersaglio.getCentroRighe();
			Cella cella = bersaglio.getCella(new Posizione(tiroRiga, tiroColonna));
			if (cella != null && cella.getComponente() != null) {
				bersaglio.eliminaComponente(tiroRiga, tiroColonna);
				bersaglio.eliminaDisconnessi();
				colpito = true;
				System.out.println("Sabotaggio inarrestabile distrugge il componente in (" + tiroRiga + "," + tiroColonna + ").\n");
				break;
			}
		}

		if (!colpito) {
			System.out.println("Falso allarme, i sabotatori si arrendono senza danneggiare la nave di " + bersaglio.getColor() + ".\n");
		}
	}
	
}
