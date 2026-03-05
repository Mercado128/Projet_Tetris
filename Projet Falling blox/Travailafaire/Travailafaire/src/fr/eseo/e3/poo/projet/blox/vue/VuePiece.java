package fr.eseo.e3.poo.projet.blox.vue;

import java.awt.Color;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

public class VuePiece  {
	public static final double MULTIPLIER_TEINTE=0.4;
	private  int taille;
	private final Piece piece;
	
	
	public VuePiece(Piece piece, int taille) {
	
		this.taille=taille;
		this.piece=piece;
		
		
	}
	
	public static Color teinte(java.awt.Color couleur){
		int r= couleur.getRed();
		int g=couleur.getGreen();
		int b=couleur.getBlue();
		int alpha= couleur.getAlpha();

		r=(int) (r+(255-r)*MULTIPLIER_TEINTE);
		g=(int) (g+(255-g)*MULTIPLIER_TEINTE);
		b=(int) (b+(255-b)*MULTIPLIER_TEINTE);
		
		return new Color(r,g,b,alpha);
	}
	
	public Piece getPiece() {
		return piece;
	}
	
	public int getTaille() {
		return taille;
	}
	
	
	public void afficherPiece(java.awt.Graphics2D g2D) {
		

		
		Coordonnees coordref= piece.getElements()[0].getCoordonnees();
		Color couleurref= piece.getElements()[0].getCouleur().getCouleurPourAffichage();
		g2D.setColor(teinte(couleurref));
		g2D.fill3DRect(coordref.getAbscisse()*taille, coordref.getOrdonnee()*taille, taille, taille, true);
		
		for(int i=1;i<piece.getElements().length;i++) {
			Coordonnees coord= piece.getElements()[i].getCoordonnees();
			Color couleur= piece.getElements()[i].getCouleur().getCouleurPourAffichage();
			g2D.setColor(couleur);
			g2D.fill3DRect(coord.getAbscisse()*taille, coord.getOrdonnee()*taille, taille, taille, true);
		}
		
		
	}
	}
	
	

