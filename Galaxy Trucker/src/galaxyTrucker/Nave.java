package galaxyTrucker;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

import carte.Livello;
import componenti.*;

public class Nave {
	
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
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,imagePath));
						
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
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,imagePath));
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
				celle[centroRighe][centroCol].setComponente(new Cabina(2,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,Connettore.multiplo,imagePath));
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
		this.equipaggioABordo = Math.max(0, equipaggioABordo);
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
	
	public void minusEnergiaNave(int nEnergia) {
		Componente tmp;
		int energia;
		for(int i=0;i<nRighe;i++)
			for(int j=0;j<nColonne;j++) {
				tmp=celle[i][j].getComponente();
				if(tmp instanceof Batteria) {
					energia=((Batteria) tmp).getNEnergie();
					if(energia>0) {
						energia=nEnergia-energia>0 ? energia : nEnergia;
						((Batteria) tmp).minusEnergia(energia);
						nEnergia-=energia;
					}	
				}
			}	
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
						if(lato==Lato.up) {
							if(j==pos)
								return true;
						}else if(lato==Lato.dw) {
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
						if (lato == Lato.up) {
							inPortata = (j == pos);
						} else if (lato == Lato.dw) {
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
		if (merce == Merce.rosso) {
			for (int i = 0; i < nRighe; i++)
				for (int j = 0; j < nColonne; j++) {
					tmp = celle[i][j].getComponente();
					if (tmp instanceof Stiva && ((Stiva) tmp).isStivaSpeciale() && ((Stiva) tmp).getStivaUtilizzabile() > 0)
						return ((Stiva) tmp).addCarico(merce);
				}
			return false;
		}
		// Per merci non rosse, usa prima le stive normali e, se piene, le stive speciali (da regolamento)
		for (int i = 0; i < nRighe; i++)
			for (int j = 0; j < nColonne; j++) {
				tmp = celle[i][j].getComponente();
				if (tmp instanceof Stiva && !((Stiva) tmp).isStivaSpeciale() && ((Stiva) tmp).getStivaUtilizzabile() > 0)
					return ((Stiva) tmp).addCarico(merce);
			}
		for (int i = 0; i < nRighe; i++)
			for (int j = 0; j < nColonne; j++) {
				tmp = celle[i][j].getComponente();
				if (tmp instanceof Stiva && ((Stiva) tmp).isStivaSpeciale() && ((Stiva) tmp).getStivaUtilizzabile() > 0)
					return ((Stiva) tmp).addCarico(merce);
			}
		return false;
	}
	
	public boolean minusStiva() {
		// Rimuove sempre la merce più preziosa (rosso > giallo > verde > blu)
		for (Merce m : Merce.values()) {
			for (int i = 0; i < nRighe; i++) {
				for (int j = 0; j < nColonne; j++) {
					Componente tmp = celle[i][j].getComponente();
					if (tmp instanceof Stiva && ((Stiva) tmp).minusCarico(m)) {
						return true;
					}
				}
			}
		}
		return false;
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
	
	private boolean verificaConnessioni(Posizione pos) {
		int riga=pos.getRiga();
		int col=pos.getColonna();
		if(riga>=nRighe||riga<0||col>=nColonne||col<0)
			return false;
		boolean connesso=true;
		Componente componente=celle[riga][col].getComponente();
		if(componente==null)
			return false;

		if(col-1>=0&&celle[riga][col-1].getComponente()!=null) {
			if(celle[riga][col-1].isUtilizzabile() && !componente.getConnettori(Lato.sx).connection(celle[riga][col-1].getComponente().getConnettori(Lato.dx))) {
				if(riga!=centroRighe||col-1!=centroCol)
					celle[riga][col-1].setConnesso(false);
				connesso=false;
				System.out.println("A");
			}
			if(!celle[riga][col-1].isConnesso())
				connesso=false;
		}
			
			
				
		if(col+1<nColonne&&celle[riga][col+1].getComponente()!=null) {
			if(celle[riga][col+1].isUtilizzabile() && !componente.getConnettori(Lato.dx).connection(celle[riga][col+1].getComponente().getConnettori(Lato.sx))) {
				if(riga!=centroRighe||col+1!=centroCol)
					celle[riga][col+1].setConnesso(false);
				connesso=false;
				System.out.println("B");
			}
			if(!celle[riga][col+1].isConnesso())
				connesso=false;
		}
			

		if(riga-1>=0&&celle[riga-1][col].getComponente()!=null) {
			if(celle[riga-1][col].isUtilizzabile() && !componente.getConnettori(Lato.up).connection(celle[riga-1][col].getComponente().getConnettori(Lato.dw))) {
				if(riga-1!=centroRighe||col!=centroCol)
					celle[riga-1][col].setConnesso(false);
				connesso=false;
				System.out.println("C");
			}
			if(!celle[riga-1][col].isConnesso())
				connesso=false;
		}
			


		if(riga+1<nRighe&&celle[riga+1][col].getComponente()!=null) {
			if(celle[riga+1][col].isUtilizzabile() && !componente.getConnettori(Lato.dw).connection(celle[riga+1][col].getComponente().getConnettori(Lato.up))) {
				if(riga+1!=centroRighe||col!=centroCol)
					celle[riga+1][col].setConnesso(false);
				connesso=false;
				System.out.println("D");
			}
			if(!celle[riga+1][col].isConnesso())
				connesso=false;
		}
			
		
		return connesso;
			
	}
	
	/*public void eliminaComponente(int riga, int col) {
		if(celle[riga][col].isUtilizzabile()&&celle[riga][col].getComponente()!=null) {
			celle[riga][col].setNotUtilizzabile();
			celle[riga][col].setComponente(null);
			if(riga+1<nRighe)
				if(verificaConnessioni(new Posizione(riga+1,col))==false)
				celle[riga+1][col].setConnesso(false);
			if(riga-1>=0)
				if(verificaConnessioni(new Posizione(riga-1,col))==false)
					celle[riga-1][col].setConnesso(false);
			if(col+1<nColonne)
				if(verificaConnessioni(new Posizione(riga,col+1))==false)
					celle[riga][col+1].setConnesso(false);
			if(col-1>=0)
				if(verificaConnessioni(new Posizione(riga,col-1))==false)
					celle[riga][col-1].setConnesso(false);
			
		}
	}*/
	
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

	public void aggiornaStatoConnessioni() {
	    // 1. Resetta lo stato di connessione di tutti i componenti.
	    for (int riga = 0; riga < nRighe; riga++) {
	        for (int col = 0; col < nColonne; col++) {
	            if (celle[riga][col].getComponente() != null) {
	                celle[riga][col].setConnesso(false);
	            }
	        }
	    }

	    // Controlla se la cabina esiste al centro. Se non c'è, esce.
	    Posizione posCabina = new Posizione(centroRighe, centroCol);
	    Componente compCabina = getCella(posCabina).getComponente();
	    if (compCabina == null || !(compCabina instanceof Cabina)) {
	        return; 
	    }
	    
	    // La cabina è sempre connessa a se stessa.
	    getCella(posCabina).setConnesso(true);

	    // 2. Avvia una ricerca a partire dalla cabina (BFS).
	    Queue<Posizione> daVisitare = new LinkedList<>();
	    Set<Posizione> giaVisitati = new HashSet<>(); 

	    daVisitare.add(posCabina);
	    giaVisitati.add(posCabina);

	    while (!daVisitare.isEmpty()) {
	        Posizione posCorrente = daVisitare.poll();
	        Componente compCorrente = getCella(posCorrente).getComponente();
	        if (compCorrente == null) continue;

	        getCella(posCorrente).setConnesso(true);

	        // 3. Controlla i vicini.
	        Posizione[] posizioniVicini = {
	            new Posizione(posCorrente.getRiga() - 1, posCorrente.getColonna()), // up
	            new Posizione(posCorrente.getRiga(), posCorrente.getColonna() + 1), // dx
	            new Posizione(posCorrente.getRiga(), posCorrente.getColonna() - 1), // sx
	            new Posizione(posCorrente.getRiga() + 1, posCorrente.getColonna())  // dw
	        };
	        
	        Lato[] latiComponenteCorrente = {Lato.up, Lato.dx, Lato.sx, Lato.dw};

	        for (int i = 0; i < 4; i++) {
	            Posizione posVicino = posizioniVicini[i];
	            
	            // Controlla che il vicino sia dentro la griglia
	            if (posVicino.getRiga() >= 0 && posVicino.getRiga() < nRighe && 
	                posVicino.getColonna() >= 0 && posVicino.getColonna() < nColonne) {
	                
	                Componente compVicino = getCella(posVicino).getComponente();
	                
	                // Se il vicino esiste e non è stato già visitato...
	                if (compVicino != null && !giaVisitati.contains(posVicino)) {
	                    
	                    Lato latoCorrente = latiComponenteCorrente[i];
	                    Lato latoOppostoVicino = latoCorrente.opposto();

	                    Connettore connCorrente = compCorrente.getConnettori(latoCorrente);
	                    Connettore connVicino = compVicino.getConnettori(latoOppostoVicino);
	                    
	                    // --- REGOLA DI CONNESSIONE FINALE ---
	                    // Un collegamento è valido se NESSUNO dei due connettori è 'assente'
	                    // e se sono compatibili tra loro secondo le regole del gioco.
	                    boolean sonoConnessi = (connCorrente != Connettore.assente &&
	                                           connVicino != Connettore.assente &&
	                                           connCorrente.connection(connVicino));

	                    if (sonoConnessi) {
	                        daVisitare.add(posVicino);
	                        giaVisitati.add(posVicino);
	                    }
	                }
	            }
	        }
	    }

	    // 4. Verifica vincoli locali: connettori adiacenti incompatibili, motori e cannoni ostruiti.
	    for (int riga = 0; riga < nRighe; riga++) {
	        for (int col = 0; col < nColonne; col++) {
	            Componente comp = celle[riga][col].getComponente();
	            if (comp == null || !celle[riga][col].isConnesso()) continue;
	            boolean eCabinaCentrale = (riga == centroRighe && col == centroCol);

	            // Controllo connettori incompatibili con i vicini (es. singolo-doppio o liscio-connettore)
	            int[][] dirs = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
	            Lato[] lati = {Lato.up, Lato.dx, Lato.sx, Lato.dw};
	            for (int d = 0; d < 4; d++) {
	                int nr = riga + dirs[d][0];
	                int nc = col + dirs[d][1];
	                if (nr >= 0 && nr < nRighe && nc >= 0 && nc < nColonne) {
	                    Componente vicino = celle[nr][nc].getComponente();
	                    if (vicino != null) {
	                        Connettore c1 = comp.getConnettori(lati[d]);
	                        Connettore c2 = vicino.getConnettori(lati[d].opposto());
	                        if (!c1.connection(c2) && !eCabinaCentrale) {
	                            celle[riga][col].setConnesso(false);
	                        }
	                    }
	                }
	            }

	            // I motori devono puntare in basso e avere la casella dietro libera
	            if (comp instanceof Motore) {
	                Motore m = (Motore) comp;
	                if (m.getPosTubiScappamento() != Lato.dw ||
	                    (riga + 1 < nRighe && celle[riga + 1][col].getComponente() != null)) {
	                    celle[riga][col].setConnesso(false);
	                }
	            }

	            // I cannoni devono avere la casella davanti alla bocca libera
	            if (comp instanceof Cannone) {
	                Cannone cn = (Cannone) comp;
	                int fr = riga, fc = col;
	                switch (cn.getPosCannoni()) {
	                    case up: fr--; break;
	                    case dw: fr++; break;
	                    case sx: fc--; break;
	                    case dx: fc++; break;
	                }
	                if (fr >= 0 && fr < nRighe && fc >= 0 && fc < nColonne && celle[fr][fc].getComponente() != null) {
	                    celle[riga][col].setConnesso(false);
	                }
	            }
	        }
	    }
	}
	
	public void eliminaDisconnessi() {
		boolean rimosso;
		do {
			rimosso = false;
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
			if (rimosso) {
				aggiornaStatoConnessioni();
			}
		} while (rimosso);
	}

	public int contaConnettoriEsposti() {
		int esposti = 0;
		int[][] dirs = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
		Lato[] lati = {Lato.up, Lato.dx, Lato.sx, Lato.dw};
		for (int r = 0; r < nRighe; r++) {
			for (int c = 0; c < nColonne; c++) {
				Componente comp = celle[r][c].getComponente();
				if (comp == null) continue;
				for (int d = 0; d < 4; d++) {
					if (comp.getConnettori(lati[d]) != Connettore.assente) {
						int nr = r + dirs[d][0];
						int nc = c + dirs[d][1];
						boolean vuoto = (nr < 0 || nr >= nRighe || nc < 0 || nc >= nColonne || celle[nr][nc].getComponente() == null);
						if (vuoto) esposti++;
					}
				}
			}
		}
		return esposti;
	}

   /* //Metodo setCella AGGIORNATO
    public boolean setCella(Posizione pos, Componente componente) {
        int riga = pos.getRiga();
        int col = pos.getColonna();
        if (riga<0 || riga>=nRighe || col<0 || col>=nColonne)
            return false;

        Cella cellaTarget=celle[riga][col];
        if(cellaTarget.getComponente()==null) { // Permetti di piazzare anche su celle non utilizzabili per "agganciarsi" 
            cellaTarget.setComponente(componente); // Piazza il componente
            aggiornaStatoConnessioni(); // Ricalcola lo stato di tutta la nave
            return cellaTarget.isUtilizzabile();
        }else {
            // Cella già occupata
            return false;
        }
    }
    

     //Metodo eliminaComponente AGGIORNATO

    public void eliminaComponente(int riga, int col) {
        if (riga<0 || riga>=nRighe || col<0 || col>=nColonne)
            return;

        Cella cellaTarget=celle[riga][col];
        if(cellaTarget.getComponente()!=null && (riga!=centroRighe&&col!=centroCol)) {
            cellaTarget.setComponente(null); // Rimuovi il componente
            
            // La cella ora è vuota. Se prima era bloccata/rossa, ora dovrebbe tornare
            // ad essere uno spazio vuoto utilizzabile (azzurrino).
            // Potremmo voler resettare il suo stato a "utilizzabile" (ma vuota).
            // Questo dipende dalle tue regole (se una cella invalidata può essere riutilizzata).
            // Per ora, assumiamo che diventi una cella vuota normale.
            cellaTarget.setUtilizzabile();
            
            aggiornaStatoConnessioni(); // Ricalcola lo stato di tutta la nave
        }
    }*/
	

	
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
	
	public void visualizzaUtilizzabileNave() {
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
