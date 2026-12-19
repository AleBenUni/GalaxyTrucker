package componenti;

public enum Lato {
	UP, DX, SX, DW;
	
	public Lato ruotaLatoOrario() {
        switch (this) {
            case UP:
                return Lato.DX;
            case DX:
                return Lato.DW;
            case DW:
                return Lato.SX;
            case SX:
                return Lato.UP;
            default:
                throw new IllegalStateException("Lato non valido");
        }
    }
	
	public String stampaLato() {
		switch (this) {
        case UP:
            return "sopra";
        case DX:
        	return "destra";
        case DW:
        	return "sotto";
        case SX:
        	return "sinistra";
        default:
            throw new IllegalStateException("Lato non valido");
    }
	}
	
	public Lato opposto() {
        switch (this) {
            case UP:  return DW;
            case DW:  return UP;
            case SX:  return DX;
            case DX:  return SX;
            default:  throw new IllegalStateException("Lato sconosciuto: " + this);
        }
    }
}
