package galaxyTrucker;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

import carte.Livello;
import componenti.*;

public class Nave {
	
	private static final int[][] DIRS = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
	private static final Lato[] LATI = {Lato.UP, Lato.DX, Lato.SX, Lato.DW};

	private Cella[][] celle;
	private int nRighe;
	private int nColonne;
	private int centroRighe;
	private int centroCol;
	private int giorniVolo;
	private String colore;
	private String imagePath;
	
	//
	private int creditoVolo;
	private int equipaggioABordo;
	//
	
	
	

	public Nave(Livello livello, String colore) {
		
		this.giorniVolo=-1;
		this.equipaggioABordo=2;
		
		switch(colore) {
			case "red":
				this.colore=colore;
				imagePath="/images/Cabina/133.jpg";
				break;
			case "green":
				this.colore=colore;
				imagePath="/images/Cabina/135.jpg";
				break;
			case "yellow":
				this.colore=colore;
				imagePath="/images/Cabina/136.jpg";
				break;
			case "blue":
				this.colore=colore;
				imagePath="/images/Cabina/134.jpg";
				break;
		}
		
		switch(livello) {
			case I:
				this.nRighe=5;
				this.nColonne=5;
				this.centroCol=2;
				this.centroRighe=2;
				this.celle=new Cella[nRighe][nColonne];
				for(int i=0;i<nRighe;i++)
					for(int j=0;j<nColonne;j++)
						if((j==0 || j==1 || j==3 || j==4)&&i==0 || (j==0 || j==4)&&i==1 || j==2&&i==4)
							celle[i][j]=new Cella(new Posizione(i,j));
						else
							celle[i][j]=new Cella(null, new Posizione(i,j));
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,imagePath));
						
				break;
			case II:
				this.nRighe=5;
				this.nColonne=7;
				this.centroCol=3;
				this.centroRighe=2;
				this.celle=new Cella[nRighe][nColonne];
				for(int i=0;i<nRighe;i++)
					for(int j=0;j<nColonne;j++)
						if((j==0 || j==1 || j==3 || j==5 || j==6)&&i==0 || (j==0 || j==6)&&i==1 || j==3&&i==4)
							celle[i][j]=new Cella(new Posizione(i,j));
						else
							celle[i][j]=new Cella(null, new Posizione(i,j));
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,imagePath));
				break;
			case III:
				this.nRighe=6;
				this.nColonne=9;
				this.centroCol=4;
				this.centroRighe=3;
				this.celle=new Cella[nRighe][nColonne];
				for(int i=0;i<nRighe;i++)
					for(int j=0;j<nColonne;j++)
						if((j==0 || j==1 || j==2 || j==3 || j==5 || j==6 || j==7 || j==8)&&i==0 || (j==0 || j==1 || j==2|| j==6 || j==7 || j==8)&&i==1 || (j==1 || j==7)&&i==2 || (j==2 || j==6)&&i==5)
							celle[i][j]=new Cella(new Posizione(i,j));
						else
							celle[i][j]=new Cella(null, new Posizione(i,j));
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,Connettore.MULTIPLO,imagePath));
				break;
		}
		
		
	}
	
	//
	public int getCreditoVolo() {
		return creditoVolo;
	}

	public void setCreditoVolo(int creditoVolo) {
		this.creditoVolo = creditoVolo;
	}
	
	public int getEquipaggioABordo() {
		return equipaggioABordo;
	}

	public void setEquipaggioABordo(int equipaggioABordo) {
		int target = Math.max(0, equipaggioABordo);
		if (target < this.equipaggioABordo) {
			riduciEquipaggioInCabine(this.equipaggioABordo - target);
		}
		this.equipaggioABordo = target;
	}

	private void riduciEquipaggioInCabine(int daRimuovere) {
		// Prima riduce dalle cabine secondarie, poi dalla cabina centrale
		for (int pass = 0; pass < 2 && daRimuovere > 0; pass++) {
			for (int i = 0; i < nRighe && daRimuovere > 0; i++) {
				for (int j = 0; j < nColonne && daRimuovere > 0; j++) {
					boolean eCentrale = (i == centroRighe && j == centroCol);
					if ((pass == 0 && eCentrale) || (pass == 1 && !eCentrale)) continue;
					Componente comp = celle[i][j].getComponente();
					if (comp instanceof Cabina) {
						Cabina cab = (Cabina) comp;
						int togli = Math.min(daRimuovere, cab.getNEquipaggio());
						if (togli > 0 && cab.removeEquipaggio(togli)) {
							daRimuovere -= togli;
						}
					}
				}
			}
		}
	}

	//
	
	
	public int getNRighe() {
		return nRighe;
	}
	
	public int getNColonne() {
		return nColonne;
	}
	
	public int getCentroRighe() {
		return centroRighe;
	}
	
	public int getCentroCol() {
		return centroCol;
	}
	
	public int getGiorniVolo() {
		return giorniVolo;
	}
	
	public void setGiorniVolo(int giorni) {
		giorniVolo=giorni;
	}
	
	public void addGiorniVolo(int giorni) {
		if(giorni>0)
			giorniVolo+=giorni;
	}
	
	public void minusGiorniVolo(int giorni) {
		if(giorni>0)
			giorniVolo-=giorni;
	}
	
	public String getColor() {
		return colore;
	}
	
	public int getEnergiaNave() {
		int nEnergia=0;
		Componente tmp;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Batteria)
					nEnergia+=((Batteria) tmp).getNEnergie();
			}
				
		return nEnergia;
	}
	
	public boolean minusEnergiaNave(int nEnergia) {
		if (nEnergia <= 0) return true;
		if (getEnergiaNave() < nEnergia) return false;
		for (int i = 0; i < nRighe && nEnergia > 0; i++) {
			for (int j = 0; j < nColonne && nEnergia > 0; j++) {
				Componente tmp = celle[i][j].getComponente();
				if (tmp instanceof Batteria) {
					Batteria bat = (Batteria) tmp;
					int energia = bat.getNEnergie();
					if (energia > 0) {
						int daUsare = Math.min(energia, nEnergia);
						bat.minusEnergia(daUsare);
						nEnergia -= daUsare;
					}
				}
			}
		}
		return nEnergia == 0;
	}
	
	public boolean isLatoProtetto(Lato lato) {
		Componente tmp;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Scudo)
					if(((Scudo) tmp).getLatoProtetto(1)==lato||((Scudo) tmp).getLatoProtetto(2)==lato)
						return true;
			}
		return false;
	}
	
	public boolean isLatoProtetto(Lato lato, int pos) {
		Componente tmp;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Cannone)
					if(((Cannone) tmp).getPosCannoni()==lato) {
						if(lato==Lato.UP) {
							if(j==pos)
								return true;
						}else if(lato==Lato.DW) {
							if(j-1<=pos&&j+1>=pos)
								return true;
						}else if(i-1<=pos&&i+1>=pos)
							return true;

					}
			}
		return false;
	}
	
	/**
	 * Restituisce 1 se c'è un cannone singolo in portata (gratis),
	 * 2 se c'è solo un cannone doppio (richiede 1 batteria), 0 se non c'è difesa.
	 */
	public int getTipoCannoneDifesa(Lato lato, int pos) {
		boolean haDoppio = false;
		for (int i = 0; i < nRighe; i++) {
			for (int j = 0; j < nColonne; j++) {
				Componente tmp = celle[i][j].getComponente();
				if (tmp instanceof Cannone) {
					Cannone cannone = (Cannone) tmp;
					if (cannone.getPosCannoni() == lato) {
						boolean inPortata = false;
						if (lato == Lato.UP) {
							inPortata = (j == pos);
						} else if (lato == Lato.DW) {
							inPortata = (j - 1 <= pos && j + 1 >= pos);
						} else {
							inPortata = (i - 1 <= pos && i + 1 >= pos);
						}
						if (inPortata) {
							if (cannone.getNCannoni() == 1) {
								return 1;
							}
							haDoppio = true;
						}
					}
				}
			}
		}
		return haDoppio ? 2 : 0;
	}

	public int getSpazioStiva() {
		Componente tmp;
		int cont=0;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Stiva)
					if(!((Stiva) tmp).isStivaSpeciale())
						cont+=((Stiva) tmp).getStivaUtilizzabile();
			}

		return cont;
	}
	
	public int getSpazioStivaSpeciale() {
		Componente tmp;
		int cont=0;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Stiva)
					if(((Stiva) tmp).isStivaSpeciale())
						cont+=((Stiva) tmp).getStivaUtilizzabile();
			}

		return cont;
	}
	
	public boolean setStiva(Merce merce) {
		Componente tmp;
		if (merce == Merce.ROSSO) {
			for (int i = 0; i < nRighe; i++)
				for (int j = 0; j < nColonne; j++) {
					tmp = celle[i][j].getComponente();
					if (tmp instanceof Stiva && ((Stiva) tmp).isStivaSpeciale() && ((Stiva) tmp).getStivaUtilizzabile() > 0)
						return ((Stiva) tmp).addCarico(merce);
				}
			return false;
		}
		// Per merci non rosse, usa prima le stive normali e, se piene, le stive speciali (da regolamento)
		Stiva specialeLibera = null;
		for (int i = 0; i < nRighe; i++) {
			for (int j = 0; j < nColonne; j++) {
				tmp = celle[i][j].getComponente();
				if (tmp instanceof Stiva) {
					Stiva stiva = (Stiva) tmp;
					if (stiva.getStivaUtilizzabile() > 0) {
						if (!stiva.isStivaSpeciale()) {
							return stiva.addCarico(merce);
						} else if (specialeLibera == null) {
							specialeLibera = stiva;
						}
					}
				}
			}
		}
		return specialeLibera != null && specialeLibera.addCarico(merce);
	}
	
	public boolean minusStiva() {
		// Rimuove sempre la merce più preziosa (ROSSO > GIALLO > VERDE > BLU) in una sola scansione
		Stiva stivaMigliore = null;
		Merce merceMigliore = null;
		for (int i = 0; i < nRighe; i++) {
			for (int j = 0; j < nColonne; j++) {
				Componente tmp = celle[i][j].getComponente();
				if (tmp instanceof Stiva) {
					Stiva stiva = (Stiva) tmp;
					if (stiva.isStivaEmpty()) continue;
					for (Merce m : stiva.getCarico()) {
						if (m != null && (merceMigliore == null || m.getValore() > merceMigliore.getValore())) {
							merceMigliore = m;
							stivaMigliore = stiva;
							if (m == Merce.ROSSO) {
								return stivaMigliore.minusCarico(merceMigliore);
							}
						}
					}
				}
			}
		}
		return stivaMigliore != null && stivaMigliore.minusCarico(merceMigliore);
	}
	
	public int calcolaPunteggio() {
		Componente tmp;
		int cont=0;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Stiva)
					if(!((Stiva) tmp).isStivaEmpty()) {
						Merce[] carico=((Stiva) tmp).getCarico();
						for(int k=0;k<carico.length;k++)
							if(carico[k]!=null)
								cont+=carico[k].getValore();
					}
	
			}
		return cont;
				
	}
	
	public int getPotenzaMotrice() {
		Componente tmp;
		int cont=0;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Motore)
					cont+=((Motore) tmp).getNTubiScappamento();
			}
		return cont;		
	}
	
	public float getPotenzaFuoco() {
		Componente tmp;
		float cont=0;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Cannone)
					cont+=((Cannone) tmp).getPotenzaFuoco();
			}
		return cont;		
	}
	
	public Cella getCella(Posizione posizione) {
		if (posizione == null) return null;
		int r = posizione.getRiga();
		int c = posizione.getColonna();
		if (r < 0 || r >= nRighe || c < 0 || c >= nColonne)
			return null;
		return celle[r][c];
	}
	
	public boolean setCella(Posizione pos, Componente componente) {
		if (pos == null || componente == null) return false;
		int riga=pos.getRiga();
		int col=pos.getColonna();
		if (riga < 0 || riga >= nRighe || col < 0 || col >= nColonne)
			return false;
		if(celle[riga][col].isUtilizzabile()&&celle[riga][col].getComponente()==null) {
			celle[riga][col].setComponente(componente);
			if (componente instanceof Cabina) {
				equipaggioABordo += ((Cabina) componente).getNEquipaggio();
			}
			aggiornaStatoConnessioni();
			return true;
		}else
			return false;
			
			
	}
	
	public void eliminaComponente(int riga, int col) {
		if (riga < 0 || riga >= nRighe || col < 0 || col >= nColonne)
			return;
		if(celle[riga][col].isUtilizzabile()&&celle[riga][col].getComponente()!=null) {
			Componente rimosso = celle[riga][col].getComponente();
			if (rimosso instanceof Cabina) {
				equipaggioABordo = Math.max(0, equipaggioABordo - ((Cabina) rimosso).getNEquipaggio());
			}
			celle[riga][col].setComponente(null);
			aggiornaStatoConnessioni();
		}
	}

	private void aggiornaConnessioniBFS() {
	    for (int riga = 0; riga < nRighe; riga++) {
	        for (int col = 0; col < nColonne; col++) {
	            if (celle[riga][col].getComponente() != null) {
	                celle[riga][col].setConnesso(false);
	            }
	        }
	    }

	    Posizione posCabina = new Posizione(centroRighe, centroCol);
	    Componente compCabina = getCella(posCabina).getComponente();
	    if (compCabina == null || !(compCabina instanceof Cabina)) {
	        return;
	    }

	    getCella(posCabina).setConnesso(true);
	    Queue<Posizione> daVisitare = new LinkedList<>();
	    Set<Posizione> giaVisitati = new HashSet<>();

	    daVisitare.add(posCabina);
	    giaVisitati.add(posCabina);

	    while (!daVisitare.isEmpty()) {
	        Posizione posCorrente = daVisitare.poll();
	        Componente compCorrente = getCella(posCorrente).getComponente();
	        if (compCorrente == null) continue;

	        getCella(posCorrente).setConnesso(true);

	        for (int i = 0; i < 4; i++) {
	            int nr = posCorrente.getRiga() + DIRS[i][0];
	            int nc = posCorrente.getColonna() + DIRS[i][1];

	            if (nr >= 0 && nr < nRighe && nc >= 0 && nc < nColonne) {
	                Posizione posVicino = new Posizione(nr, nc);
	                Componente compVicino = celle[nr][nc].getComponente();

	                if (compVicino != null && !giaVisitati.contains(posVicino)) {
	                    Lato latoCorrente = LATI[i];
	                    Connettore connCorrente = compCorrente.getConnettori(latoCorrente);
	                    Connettore connVicino = compVicino.getConnettori(latoCorrente.opposto());

	                    boolean sonoConnessi = (connCorrente != Connettore.ASSENTE &&
	                                           connVicino != Connettore.ASSENTE &&
	                                           connCorrente.connection(connVicino));

	                    if (sonoConnessi) {
	                        daVisitare.add(posVicino);
	                        giaVisitati.add(posVicino);
	                    }
	                }
	            }
	        }
	    }
	}

	private boolean haViolazioneLocale(int riga, int col) {
	    Componente comp = celle[riga][col].getComponente();
	    if (comp == null || (riga == centroRighe && col == centroCol)) {
	        return false;
	    }

	    // Connettori incompatibili con vicini (es. singolo-doppio o liscio-connettore)
	    for (int d = 0; d < 4; d++) {
	        int nr = riga + DIRS[d][0];
	        int nc = col + DIRS[d][1];
	        if (nr >= 0 && nr < nRighe && nc >= 0 && nc < nColonne) {
	            Componente vicino = celle[nr][nc].getComponente();
	            if (vicino != null) {
	                Connettore c1 = comp.getConnettori(LATI[d]);
	                Connettore c2 = vicino.getConnettori(LATI[d].opposto());
	                if (!c1.connection(c2)) {
	                    return true;
	                }
	            }
	        }
	    }

	    // I motori devono puntare in basso e avere la casella dietro libera
	    if (comp instanceof Motore) {
	        Motore m = (Motore) comp;
	        if (m.getPosTubiScappamento() != Lato.DW ||
	            (riga + 1 < nRighe && celle[riga + 1][col].getComponente() != null)) {
	            return true;
	        }
	    }

	    // I cannoni devono avere la casella davanti alla bocca libera
	    if (comp instanceof Cannone) {
	        Cannone cn = (Cannone) comp;
	        int fr = riga, fc = col;
	        switch (cn.getPosCannoni()) {
	            case UP: fr--; break;
	            case DW: fr++; break;
	            case SX: fc--; break;
	            case DX: fc++; break;
	        }
	        if (fr >= 0 && fr < nRighe && fc >= 0 && fc < nColonne && celle[fr][fc].getComponente() != null) {
	            return true;
	        }
	    }

	    return false;
	}

	public void aggiornaStatoConnessioni() {
	    aggiornaConnessioniBFS();

	    for (int riga = 0; riga < nRighe; riga++) {
	        for (int col = 0; col < nColonne; col++) {
	            if (celle[riga][col].isConnesso() && haViolazioneLocale(riga, col)) {
	                celle[riga][col].setConnesso(false);
	            }
	        }
	    }
	}
	
	public void eliminaDisconnessi() {
		boolean rimosso;
		do {
			rimosso = false;
			// 1. Rimuovi tutti i componenti non raggiungibili dalla cabina centrale
			aggiornaConnessioniBFS();
			for (int riga = 0; riga < nRighe; riga++) {
		        for (int col = 0; col < nColonne; col++) {
		            Componente comp = celle[riga][col].getComponente();
		            if (comp != null && !celle[riga][col].isConnesso()) {
		                if (comp instanceof Cabina) {
		                    equipaggioABordo = Math.max(0, equipaggioABordo - ((Cabina) comp).getNEquipaggio());
		                }
		                celle[riga][col].setComponente(null);
		                rimosso = true;
		            }
		        }
		    }
			// 2. Se restano violazioni locali, rimuovi un componente alla volta per non eliminare entrambi i vicini
			if (!rimosso) {
				outer:
				for (int riga = 0; riga < nRighe; riga++) {
					for (int col = 0; col < nColonne; col++) {
						if (haViolazioneLocale(riga, col)) {
							Componente comp = celle[riga][col].getComponente();
							if (comp instanceof Cabina) {
								equipaggioABordo = Math.max(0, equipaggioABordo - ((Cabina) comp).getNEquipaggio());
							}
							celle[riga][col].setComponente(null);
							rimosso = true;
							break outer;
						}
					}
				}
			}
		} while (rimosso);
		aggiornaStatoConnessioni();
	}

	public int contaConnettoriEsposti() {
		int esposti = 0;
		for (int r = 0; r < nRighe; r++) {
			for (int c = 0; c < nColonne; c++) {
				Componente comp = celle[r][c].getComponente();
				if (comp == null) continue;
				for (int d = 0; d < 4; d++) {
					if (comp.getConnettori(LATI[d]) != Connettore.ASSENTE) {
						int nr = r + DIRS[d][0];
						int nc = c + DIRS[d][1];
						boolean vuoto = (nr < 0 || nr >= nRighe || nc < 0 || nc >= nColonne || celle[nr][nc].getComponente() == null);
						if (vuoto) esposti++;
					}
				}
			}
		}
		return esposti;
	}

	public void visualizzaNave() {
		Componente comp;
		for(int i=0;i<nRighe;i++) {
			for(int j=0;j<nColonne;j++)
				if(celle[i][j].isUtilizzabile()) {
					comp=celle[i][j].getComponente();
					 if (comp instanceof Cabina) {
		                    // Esempio: "C(2)"
		                    System.out.printf("%-5s", "C(" + ((Cabina) comp).getNEquipaggio() + ")");
		                } else if (comp instanceof Batteria) {
		                    // Esempio: "B(2)"
		                	System.out.printf("%-5s", "B(" + ((Batteria) comp).getNEnergie() + ")");
		                } else if (comp instanceof Cannone) {
		                    // Esempio: "Cn(3)"
		                	System.out.printf("%-5s", "Cn(" + ((Cannone) comp).getNCannoni() + ")");
		                } else if (comp instanceof Motore) {
		                    // Esempio: "M(3)"
		                	System.out.printf("%-5s", "M(" + ((Motore) comp).getNTubiScappamento() + ")");
		                } else if (comp instanceof Stiva) {
		                	System.out.printf("%-5s", "S(" + ((Stiva) comp).getGrandezzaStiva() + ")");
		                } else if (comp instanceof Scudo) {
		                    // Esempio: "Sc" (non ha capacità)
		                	System.out.printf("%-5s", "Sc");
		                } else if (comp instanceof ModuloStrutturale) {
		                    // Esempio: "Sc" (non ha capacità)
		                	System.out.printf("%-5s", "+");
		                } else {
		                	System.out.printf("%-5s", "o");
		                }
				}
					
				else
					System.out.printf("%-5s"," ");
			System.out.print("\n");	
		}
	}
	
	public void visualizzaConnessioniNave() {
		System.out.print("\n");	
		for(int i=0;i<nRighe;i++) {
			for(int j=0;j<nColonne;j++)
				if(celle[i][j].isConnesso()) {
					System.out.print("1");
				}
				else
					System.out.print("0");
			System.out.print("\n");	
		}
	}
}
