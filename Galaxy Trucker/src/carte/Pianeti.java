package carte;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import componenti.Merce;
import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;

public class Pianeti extends Carta{
	private final List<Pianeta> pianeti;
	
	public Pianeti(Integer id, String nome, Livello livello, int ggVolo, int merce, int equipaggio,
			int credito, List<Pianeta> pianeti) {
		super(id, NomeSpeciale.PIANETI, nome, livello, ggVolo, merce, equipaggio, credito);
		this.pianeti=pianeti;
	}

	public List<Pianeta> getPianeti() {
		return pianeti;
	}

	@Override
	public String toString() {
		return " Ci sono " + pianeti.size() + " pianeti. Abbiamo " + pianeti;
	}
	
	@Override
	public void attivaCarta(Gioco flotta) {
	    List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
	    List<Pianeta> disponibili = new ArrayList<>(this.pianeti);
	    List<Nave> atterrati = new ArrayList<>();
	    Scanner scanner = flotta.getScanner();

	    for (int i = 0; i < flotta.getNGiocatori(); i++) {
	        if (disponibili.isEmpty()) {
	            System.out.println("Non ci sono più pianeti liberi.");
	            break;
	        }
	        Nave nave = ordinate.get(i);
	        int scelta = -1;
	        while (scelta != 0 && scelta != 1) {
	            System.out.print(" Ci sono " + disponibili.size() + " pianeti disponibili: " + disponibili
	                + "\nGiocatore " + nave.getColor()
	                + ", vuoi atterrare su un pianeta e perdere " + this.getGiorniVolo() + " giorni? (0=No, 1=Si): ");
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
	            Pianeta pianetaScelto = null;
	            while (pianetaScelto == null) {
	                System.out.print("Scegli un pianeta (1-" + disponibili.size() + "): ");
	                String line = scanner.nextLine().trim();
	                try {
	                    int idx = Integer.parseInt(line) - 1;
	                    if (idx >= 0 && idx < disponibili.size()) {
	                        pianetaScelto = disponibili.remove(idx);
	                    } else {
	                        System.out.println("Indice non valido! Inserisci un numero tra 1 e " + disponibili.size() + ".");
	                    }
	                } catch (NumberFormatException e) {
	                    System.out.println("Indice non valido! Inserisci un numero tra 1 e " + disponibili.size() + ".");
	                }
	            }
	            atterrati.add(nave);
	            for (Map.Entry<Merce, Integer> e : pianetaScelto.getMercexPianeta().entrySet()) {
	                Merce tipo = e.getKey();
	                int quantita = e.getValue();
	                int caricate = 0;
	                for (int q = 0; q < quantita; q++) {
	                    if (nave.setStiva(tipo)) {
	                        caricate++;
	                    } else {
	                        System.out.println("Caricate " + caricate + " di " + quantita
	                            + " merci " + tipo + " sulla nave " + nave.getColor() + ".");
	                        break;
	                    }
	                }
	                if (caricate == quantita) {
	                    System.out.println("Caricate tutte e " + quantita
	                        + " merci " + tipo + " sulla nave " + nave.getColor() + ".");
	                }
	            }
	        }
	    }

	    // Arretra i giocatori atterrati in ordine inverso di rotta (da regolamento)
	    for (int i = atterrati.size() - 1; i >= 0; i--) {
	        atterrati.get(i).minusGiorniVolo(this.getGiorniVolo());
	    }
	}



}
