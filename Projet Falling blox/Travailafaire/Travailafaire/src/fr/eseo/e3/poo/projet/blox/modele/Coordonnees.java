package fr.eseo.e3.poo.projet.blox.modele;

public class Coordonnees {
	private int abscisse;
	private int ordonnee;
	
	
	public Coordonnees(int abscisse, int ordonnee) {
		this.abscisse=abscisse;
		this.ordonnee=ordonnee;
	}
	
	public int getAbscisse() {
		return abscisse;
	}
	
	public int getOrdonnee() {
		return ordonnee;
	}
	
	public void setAbscisse(int abscisse) {
		this.abscisse=abscisse;
	}
	
	public void setOrdonnee(int ordonnee) {
		this.ordonnee=ordonnee;
	}
	
	public String toString() {
		return "("+getAbscisse() + ", "+getOrdonnee()+ ")";
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj==this) {
			return true;
		}
		if(!(obj instanceof Coordonnees)) {
			return false;
		}
		Coordonnees other= (Coordonnees)obj;
		
		return this.abscisse==other.abscisse && this.ordonnee==other.ordonnee;
	}
	
	@Override
	public int hashCode() {
		int result= 1;
		result=31*result+abscisse;
		result=31*result+ordonnee;
		return result;
	}

	
	
	 
	
}
