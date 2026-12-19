package carte;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class NaveAbbandonata extends Carta {
	
	public NaveAbbandonata(Integer id, String nome, Livello livello, int ggVolo, int merce,
			int equipaggio, int credito) {
		super(id, NomeSpeciale.NAVE_ABBANDONATA, nome, livello, ggVolo, merce, equipaggio, credito);
	}

	@Override
	public String toString() {
		return super.toString(); 
	}
	
	
	@Override
	public void attivaCarta(Gioco flotta) {
	    List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
	    Scanner scanner = flotta.getScanner();
	    
	    int costoEquipaggio = Math.abs(this.getEquipaggio());
	    for (int i = 0; i < flotta.getNGiocatori(); i++) {
	        Nave nave = ordinate.get(i);
	        if (nave.getEquipaggioABordo() < costoEquipaggio) {
	            System.out.println("Giocatore " + nave.getColor() + " non ha abbastanza equipaggio ("
	                + nave.getEquipaggioABordo() + "/" + costoEquipaggio + ") per la Nave Abbandonata.");
	            continue;
	        }
	    	System.out.println("Giocatore " + nave.getColor() + " vuoi, in cambio di " + costoEquipaggio + " pedine equipaggio e " + this.getGiorniVolo() + " giorni di viaggio in meno, guadagnare " + this.getCredito() + " crediti?");
	        
	        boolean accettato = false;
	        boolean controllo = false;
	        do {
	            System.out.print("Scelta (0=No, 1=Si): ");
	            try {
	                int scelta = scanner.nextInt();
	                scanner.nextLine();
	                
	                if (scelta == 1) {
	                    applicaEffetti(nave);
	                    accettato = true;
	                    controllo = true;
	                } else if (scelta == 0) {
	                    controllo = true;
	                } else {
	                    System.out.println("Input non valido! Inserire 0 o 1.");
	                }
	            } catch (InputMismatchException e) {
	                System.out.println("Errore! Inserisci un numero intero (0 o 1).");
	                scanner.nextLine();
	            }
	        } while (!controllo);
	        if (accettato) {
	            break;
	        }
	    }

	}
}