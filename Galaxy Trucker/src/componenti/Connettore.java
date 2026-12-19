package componenti;

public enum Connettore {
	ASSENTE, SINGOLO, DOPPIO, MULTIPLO;
	
	public boolean connection(Connettore connettore) {
		if(this==MULTIPLO&&connettore!=ASSENTE || this!=ASSENTE&&connettore==MULTIPLO)
			return true;
		else if(this==ASSENTE&&connettore==ASSENTE)
			return true;
		else if(this==connettore)
			return true;
		else
			return false;
	}
}
