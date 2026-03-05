package fr.eseo.e3.poo.projet.blox.controleur;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

public class PieceDeplacement extends java.awt.event.MouseAdapter {
	
	
	private VuePuits vuePuits;
	private Puits puits;
	
	
	public PieceDeplacement(VuePuits vuepuits) {
		this.vuePuits=vuepuits;
		this.puits= vuepuits.getPuits();
		this.vuePuits.addMouseMotionListener(this);
		this.vuePuits.addMouseListener(this);
		this.vuePuits.addMouseWheelListener(this);
	}
	
	 private int dernierecolonne;
	  private boolean prmierfois = true;
	  
	  public void mouseEntered(MouseEvent event) {
	        this.prmierfois = true;
	    }
	  @Override
	    public void mouseMoved(MouseEvent event) {
	        if (this.puits.getPieceActuelle() != null) {
	            int colactuelle = event.getX() / this.vuePuits.getTaille();

	            if (prmierfois) {
	            	prmierfois = false;
	                this.dernierecolonne= colactuelle;
	            } else if (colactuelle != this.dernierecolonne) {
	                int dx = colactuelle - this.dernierecolonne;
	                
	              

	                if (dx > 0) {
	                    puits.deplacerPieceDroite();
	                } else {
	                    puits.deplacerPieceGauche();
	                }

	                this.dernierecolonne = colactuelle;
	            }
	        }
	        this.vuePuits.repaint();
	    }
	
	  
	  public void mouseWheelMoved(MouseWheelEvent event) {
		  
		  if(this.puits.getPieceActuelle()!=null) {
			  if(event.getWheelRotation()>0) {
				  for(int i=0; i<4; i++) {
					  int ordonnee=  this.puits.getPieceActuelle().getElements()[i].getCoordonnees().getOrdonnee();
					  this.puits.getPieceActuelle().getElements()[i].getCoordonnees().setOrdonnee(ordonnee+1);
				  }
			  }
		  }
	  }
	
	

}
