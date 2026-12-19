package carte;

import java.util.List;
import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class PolvereStellare extends Carta {

	public PolvereStellare(Integer id, String nome, Livello livello, int ggVolo, int merce,
			int equipaggio, int credito) {
		super(id, NomeSpeciale.POLVERE_STELLARE, nome, livello, ggVolo, merce, equipaggio, credito);
	}
	
	@Override
	public void attivaCarta(Gioco flotta) {
		List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
		// In ordine inverso di rotta, ogni giocatore perde 1 giorno di volo per connettore esposto
		for (int i = ordinate.size() - 1; i >= 0; i--) {
			Nave nave = ordinate.get(i);
			int connettoriEsposti = nave.contaConnettoriEsposti();
			System.out.println("Giocatore " + nave.getColor() + " ha " + connettoriEsposti + " connettori esposti e perde " + connettoriEsposti + " giorni di volo.");
			nave.minusGiorniVolo(connettoriEsposti);
		}
	}
	
	@Override
	public String toString() {
		return super.toString();	
	}
	
}
