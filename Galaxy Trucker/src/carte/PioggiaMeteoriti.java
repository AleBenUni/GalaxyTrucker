package carte;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import componenti.Componente;
import componenti.Connettore;
import componenti.Lato;
import galaxyTrucker.Gioco;
import galaxyTrucker.Nave;
import galaxyTrucker.Posizione;

public class PioggiaMeteoriti extends Carta{
	private static final Random RAND = new Random();
	private final List<Meteorite> meteoriti;

	public PioggiaMeteoriti(Integer id, String nome, Livello livello, int ggVolo, int merce,
			int equipaggio, int credito, List<Meteorite> meteoriti) {
		super(id, NomeSpeciale.PIOGGIA_METEORITI , nome, livello, ggVolo, merce, equipaggio, credito);
		this.meteoriti=meteoriti;
	}
	
	@Override
	public String toString() {
		return super.toString() + " Che prevede (in ordine di arrivo) " + meteoriti;
	}
	
	private Posizione trovaPrimoImpatto(Nave nave, Lato lato, int idx) {
	    int nR = nave.getNRighe();
	    int nC = nave.getNColonne();
	    if (lato == Lato.UP && idx >= 0 && idx < nC) {
	        for (int r = 0; r < nR; r++) {
	            if (nave.getCella(new Posizione(r, idx)).getComponente() != null)
	                return new Posizione(r, idx);
	        }
	    } else if (lato == Lato.DW && idx >= 0 && idx < nC) {
	        for (int r = nR - 1; r >= 0; r--) {
	            if (nave.getCella(new Posizione(r, idx)).getComponente() != null)
	                return new Posizione(r, idx);
	        }
	    } else if (lato == Lato.SX && idx >= 0 && idx < nR) {
	        for (int c = 0; c < nC; c++) {
	            if (nave.getCella(new Posizione(idx, c)).getComponente() != null)
	                return new Posizione(idx, c);
	        }
	    } else if (lato == Lato.DX && idx >= 0 && idx < nR) {
	        for (int c = nC - 1; c >= 0; c--) {
	            if (nave.getCella(new Posizione(idx, c)).getComponente() != null)
	                return new Posizione(idx, c);
	        }
	    }
	    return null;
	}

	private int leggiSceltaBinaria(Scanner scanner, String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        try {
	            int scelta = scanner.nextInt();
	            scanner.nextLine();
	            if (scelta == 0 || scelta == 1) return scelta;
	        } catch (InputMismatchException e) {
	            scanner.nextLine();
	        }
	        System.out.println("Input non valido! Inserisci 0 o 1.");
	    }
	}

	@Override
	public void attivaCarta(Gioco flotta) {
	    List<Nave> ordinate = flotta.getFlottaNaveOrdinata();
	    Scanner scanner = flotta.getScanner();

	    for (Meteorite m : meteoriti) {
	        int tiroDadi = RAND.nextInt(6) + 1 + RAND.nextInt(6) + 1; // somma 2d6: 2..12 (centro=7)
	        System.out.println("\nLancio dei dadi per " + m + ", risultato: " + tiroDadi);

	        for (Nave nave : ordinate) {
	            int idx = (m.getLato() == Lato.UP || m.getLato() == Lato.DW)
	                    ? (tiroDadi - 7 + nave.getCentroCol())
	                    : (tiroDadi - 7 + nave.getCentroRighe());

	            Posizione impatto = trovaPrimoImpatto(nave, m.getLato(), idx);
	            if (impatto == null) {
	                System.out.println("Meteorite manca la nave di " + nave.getColor() + ".");
	                continue;
	            }

	            Componente colpito = nave.getCella(impatto).getComponente();
	            boolean difeso = false;

	            if (m.getDimensione() == Dimensione.PICCOLO) {
	                // Un meteorite piccolo rimbalza su un lato liscio rivolto verso la direzione di arrivo
	                if (colpito.getConnettori(m.getLato()) == Connettore.ASSENTE) {
	                    System.out.println("Giocatore " + nave.getColor() + ": meteorite piccolo rimbalza sul lato liscio.");
	                    difeso = true;
	                } else if (nave.isLatoProtetto(m.getLato()) && nave.getEnergiaNave() >= 1) {
	                    int scelta = leggiSceltaBinaria(scanner,
	                            "Giocatore " + nave.getColor() + ", meteorite piccolo su connettore esposto! Usare scudo (1 energia)? (0=No, 1=Si): ");
	                    if (scelta == 1) {
	                        nave.minusEnergiaNave(1);
	                        System.out.println("Difesa riuscita con lo scudo!");
	                        difeso = true;
	                    }
	                }
	            } else {
	                // Meteorite grande: si ferma solo con un cannone puntato verso la direzione di arrivo
	                int tipoCannone = nave.getTipoCannoneDifesa(m.getLato(), idx);
	                if (tipoCannone == 1) {
	                    int sceltaC = leggiSceltaBinaria(scanner,
	                            "Giocatore " + nave.getColor() + ", cannone singolo a portata (gratis). Usarlo? (0=No, 1=Si): ");
	                    if (sceltaC == 1) {
	                        System.out.println("Difesa riuscita con il cannone singolo!");
	                        difeso = true;
	                    }
	                } else if (tipoCannone == 2 && nave.getEnergiaNave() >= 1) {
	                    int sceltaC = leggiSceltaBinaria(scanner,
	                            "Giocatore " + nave.getColor() + ", cannone doppio a portata (1 energia). Usarlo? (0=No, 1=Si): ");
	                    if (sceltaC == 1) {
	                        nave.minusEnergiaNave(1);
	                        System.out.println("Difesa riuscita con il cannone doppio!");
	                        difeso = true;
	                    }
	                }
	            }

	            if (!difeso) {
	                nave.eliminaComponente(impatto.getRiga(), impatto.getColonna());
	                nave.eliminaDisconnessi();
	                System.out.println("Giocatore " + nave.getColor() + ": meteorite " + m.getDimensione()
	                        + " distrugge componente in (" + impatto.getRiga() + "," + impatto.getColonna() + ").");
	            }
	        }
	    }
	}
}