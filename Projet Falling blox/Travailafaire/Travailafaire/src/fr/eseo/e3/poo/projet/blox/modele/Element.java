package fr.eseo.e3.poo.projet.blox.modele;

public class Element {
	 	private Coordonnees coordonnees;
	 	private Couleur couleur;
	 	
	 	
		public Element(Coordonnees coordonnees) {
			this.coordonnees=coordonnees;
			this.couleur= Couleur.ROUGE;
		}
		

		public Element(int abscisse, int ordonnee) {
			this.coordonnees= new Coordonnees (abscisse,ordonnee);
			this.couleur= Couleur.ROUGE;
		}
		
		public Element(Coordonnees coordonnees, Couleur couleur) { 
			this.coordonnees=coordonnees;
			this.couleur= couleur;
		}
		
		public Element(int abscisse, int ordonnee, Couleur couleur) {
			this.coordonnees= new Coordonnees (abscisse,ordonnee);
			this.couleur= couleur;
		}
		
		public Coordonnees getCoordonnees() {
			return coordonnees;
		}
		
		public Couleur getCouleur() {
			return couleur;
		}
		
		public void setCouleur(Couleur couleur) {
			this.couleur=couleur;
		}
		
		public void setCoordonnees(Coordonnees coordonnees) {
			this.coordonnees=coordonnees;
		}
		
		public String toString() {
			return getCoordonnees().toString()+" - "+getCouleur();
		}
		
		@Override
		public boolean equals(Object obj) {
			if(obj==this) {
				return true;
			}
			if(!(obj instanceof Element)) {
				return false;
			}
			Element other= (Element)obj;
			
			return this.coordonnees.equals(other.coordonnees) && this.couleur==other.couleur;
		}
		
		@Override
		public int hashCode() {
			int result= 1;
			result=31*result+coordonnees.hashCode();
			result=31*result+couleur.hashCode();
			return result;
		}
		
		public void deplacerDe(int deltaX, int deltaY) {
			int	x=this.coordonnees.getAbscisse();
			this.coordonnees.setAbscisse(x+deltaX);
			int y= this.coordonnees.getOrdonnee();
			this.coordonnees.setOrdonnee(y+deltaY);
			
		}
		
		   public boolean collision(Element element) {
		        return this.coordonnees.equals(element.getCoordonnees());
		    }
		

}
