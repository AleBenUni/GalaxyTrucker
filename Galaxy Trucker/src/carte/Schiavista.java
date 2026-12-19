package carte;

import java.util.List;
import java.util.Scanner;

import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class Schiavista extends Carta{
	//i cannoni per questo file sono merce, che verra settato a 0 (parlo di merce)
	private int cannonateRichieste;
	public Schiavista(Integer id, String nome ,Livello livello, int ggVolo, int merce, int equipaggio, int credito) {
		super(id, NomeSpeciale.SCHIAVISTI, nome, livello, ggVolo, merce, equipaggio, credito);
		this.cannonateRichieste=merce;
		setMerce(0);
	}
	public int getCannonateRichieste() {
		return cannonateRichieste;
	}
	public void setCannonateRichieste(int cannonateRichieste) {
		this.cannonateRichieste = cannonateRichieste;
	}
	
	@Override
	public String toString() {
		return " Per difenderti avrai bisogno di almeno " + getCannonateRichieste() + " o più potenza di fuoco. " + Math.abs(getEquipaggio()) + " membri del tuo equipaggio saranno coinvolti in questo attacco";
	}
	
	@Override 
	public void attivaCarta(Gioco flotta) { 
	    List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
	    Scanner scanner = flotta.getScanner();
	    int perditaEquipaggio = Math.abs(this.getEquipaggio());
	    
	    System.out.println(toString() + 
	        "\nSarete attaccati in ordine di rotta. Sconfiggere il nemico vi darà crediti ma vi rallenterà. Rinunciare alla ricompensa vi fa evitare di perdere giorni.\n");

	    for (int i = 0; i < flotta.getNGiocatori(); i++) {
	        Nave nave = ordinate.get(i);
	        float potenza = nave.getPotenzaFuoco();
	        System.out.println("È il turno di: " + nave.getColor() + " (potenza di fuoco: " + potenza + ")");

	        if (potenza > this.cannonateRichieste) {
	            System.out.println("Hai sconfitto gli Schiavisti! Vuoi riscuotere " + this.getCredito()
	                + " crediti perdendo " + this.getGiorniVolo() + " giorni di volo? (s/n)");
	            String scelta = scanner.nextLine().trim();

	            if (scelta.equalsIgnoreCase("s")) {
	                System.out.println("Guadagni " + this.getCredito() + " crediti e perdi " + this.getGiorniVolo() + " giorni di volo.");
	                nave.setCreditoVolo(nave.getCreditoVolo() + this.getCredito());
	                nave.minusGiorniVolo(this.getGiorniVolo());
	            } else {
	                System.out.println("Rinunci alla ricompensa e non perdi giorni di volo.");
	            }
	            System.out.println("Gli Schiavisti sono stati sconfitti e se ne vanno.\n");
	            break;
	        } else if (potenza == this.cannonateRichieste) {
	            System.out.println("Pareggio! Non subisci danni, ma gli Schiavisti passano al giocatore successivo.");
	        } else {
	            System.out.println("Non hai abbastanza potenza di fuoco per batterli (" + potenza + 
	                "). Gli Schiavisti ti costringono a rinunciare a " + perditaEquipaggio + " membri del tuo equipaggio.");

	            nave.setEquipaggioABordo(Math.max(0, nave.getEquipaggioABordo() - perditaEquipaggio));
	        }

	        System.out.println();
	    }
	}

}


