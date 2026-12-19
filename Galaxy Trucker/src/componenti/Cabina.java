package componenti;

public class Cabina extends Componente{
	private int nEquipaggio;
	private Equipaggio tipoEquipaggio;
	private int postiEquipaggio;
	
	public Cabina(int postiEquipaggio, Connettore up, Connettore dx, Connettore sx, Connettore dw, String imagePath) {
		super(up,dx,sx,dw,imagePath);
		this.postiEquipaggio=postiEquipaggio;
		this.nEquipaggio=postiEquipaggio;
		this.tipoEquipaggio=Equipaggio.UMANO;
	}
	
	public void setTipoEquipaggio(Equipaggio tipoEquipaggio) {
		this.tipoEquipaggio=tipoEquipaggio;
	}
	
	public Equipaggio getTipoEquipaggio() {
		return tipoEquipaggio;
	}
	
	public int getPostiEquipaggio() {
		return postiEquipaggio;
	}
	
	public int getNEquipaggio() {
		return nEquipaggio;
	}
	
	public boolean removeEquipaggio(int nEquipaggio) {
		if(this.nEquipaggio-nEquipaggio>=0&&nEquipaggio>0) {
			this.nEquipaggio-=nEquipaggio;
			return true;
		}
			
		return false;
	}
	
	public boolean addEquipaggio(Equipaggio tipoEquipaggio) {
		if(this.tipoEquipaggio==tipoEquipaggio&&nEquipaggio+1<=postiEquipaggio) {
			nEquipaggio++;
			return true;
		}
		return false;	
	}
}
