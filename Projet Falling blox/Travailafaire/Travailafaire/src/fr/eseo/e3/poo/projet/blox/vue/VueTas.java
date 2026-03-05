package fr.eseo.e3.poo.projet.blox.vue;

import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Tas;

public class VueTas {
		public static final double MULTIPLIER_NUANCE= 0.4;
		
		private final VuePuits vuePuits;
		private final Tas tas;
				
		public VueTas(VuePuits vuepuits) {
			this.vuePuits=vuepuits;
			this.tas=this.vuePuits.getPuits().getTas();
		}
		
		public static java.awt.Color nuance(java.awt.Color couleur){
			int rouge= couleur.getRed();
			int vert= couleur.getGreen();
			int bleu= couleur.getBlue();
			
			rouge= (int) (rouge * (1 - MULTIPLIER_NUANCE));
			vert=  (int) (vert * (1 - MULTIPLIER_NUANCE));
			bleu=  (int) (bleu * (1 - MULTIPLIER_NUANCE));
			
			return new java.awt.Color (rouge,vert,bleu);
			
		}
		
		public void afficher(java.awt.Graphics2D g2D) {
			int taille = this.vuePuits.getTaille();
			for(int i=0; i<this.tas.getElements().size();i++) {
				
				 Coordonnees coordonnees = this.tas.getElements().get(i).getCoordonnees();
	                int x = coordonnees.getAbscisse() * taille;
	                int y = coordonnees.getOrdonnee() * taille;
	                java.awt.Color couleur = this.tas.getElements().get(i).getCouleur().getCouleurPourAffichage();

	                g2D.setColor(nuance(couleur));
	                g2D.fill3DRect(x, y, taille, taille, false);
			}
		}
		
		public VuePuits getVuePuits() {
			return vuePuits;
		}
}
