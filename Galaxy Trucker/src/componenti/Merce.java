package componenti;

public enum Merce {
	ROSSO (4), 
	GIALLO (3), 
	VERDE (2), 
	BLU (1);
	
	protected final int valore;
	
	Merce(int valore){
		this.valore = valore;
	}
	
	public int getValore() {
		return valore;
	}
	
}
