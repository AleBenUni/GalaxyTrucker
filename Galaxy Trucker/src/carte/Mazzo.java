package carte;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import galaxyTrucker.Gioco;

public class Mazzo {
	private static final String CSV = "src/carte/carte.csv";
	private static final Random R = new Random();
	private Map<Integer, Carta> mazzo;
	
	private void caricaMazzo(String csvPath) {
		try {
            mazzo = CaricaCSV.loadMap(csvPath);
            if (mazzo == null) {
            	System.err.printf("Verrà generato un mazzo vuoto\n");
            	empty();
            }
        } catch (IOException e) {
        	 System.err.println("Errore caricamento mazzo: " + e.getMessage());
        	 empty();
        	 System.err.printf("Il mazzo di 0 carte è pronto\n");
        }
	}
	 
	public Mazzo(boolean vuoto) {
		if(vuoto)
			empty();
		else
	        caricaMazzo(CSV);
	}
	
	private void empty() {
		mazzo = new HashMap<>();
	}
	
	private int casuale() {
		if (mazzo.isEmpty()) {
			throw new DoveSonoFiniteLeMieCarte();
		}
		int targetIdx = R.nextInt(mazzo.size());
		int i = 0;
		for (Integer id : mazzo.keySet()) {
			if (i++ == targetIdx) {
				return id;
			}
		}
		throw new DoveSonoFiniteLeMieCarte();
    }
	
	public Carta pescadalMazzo() {
		Carta carta;
		try {
			 carta = mazzo.remove(casuale());
		} catch (DoveSonoFiniteLeMieCarte e) {
			carta = e.getCartaEmergenza();
		}
		return carta;
	}
	
	public void aggiungiAlMazzo(Carta pescata) {
		mazzo.put(pescata.getId(), pescata);
	}
	
	public void rivelaCarteMazzo() {
		System.out.println("\nCi sono " + mazzo.size() + " carte nel mazzo.");
	        for (Entry<Integer, Carta> carta : mazzo.entrySet()) {
	            System.out.printf("ID: " + carta.getKey() + " = " + carta.getValue() + "\n");
	    }
	}
	
	private Carta pescaPerLivello(Livello livello) {
		if (mazzo.isEmpty()) {
            return null;
        }
		List<Integer> candidati = new ArrayList<>();
		for (Entry<Integer, Carta> entry : mazzo.entrySet()) {
			if (entry.getValue().getLivello() == livello) {
				candidati.add(entry.getKey());
			}
		}
		if (candidati.isEmpty()) {
			return null;
		}
		Integer idCasuale = candidati.get(R.nextInt(candidati.size()));
		return mazzo.remove(idCasuale);
	}
	
	public void trasferisciCartaDaMazzo(Livello carta, Mazzo dacuiTrasferire) {
		Carta inMovimento  = dacuiTrasferire.pescaPerLivello(carta);
		if (inMovimento != null) {
			this.mazzo.put(inMovimento.getId(), inMovimento);
		} else {
			System.err.println(" Sono terminate le carte del Livello "+carta+". Trasferimento annullato");
		}
	}
	
	public void unisciMazzi(Mazzo dacuiTrasferire) {
		 mazzo.putAll(dacuiTrasferire.mazzo);
		 dacuiTrasferire.mazzo.clear();
	}
	
	public void svuotaMazzo() {
		mazzo.clear();
	}
	
	public void pescaAttivaEffetto(Gioco flotta) {
		Carta pescata = pescadalMazzo();
		pescata.attivaCarta(flotta);
	}
	
	public int dimensioneMazzo()
	{
		return mazzo.size();
	}
	
}

