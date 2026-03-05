package fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos;

import java.util.ArrayList;
import java.util.List;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Element;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

public abstract class Tetromino implements Piece {
	private Element[] elements;
	private Puits puits;
	public Tetromino(Coordonnees coordonnees, Couleur couleur) {
		elements= new Element[4]; 
		setElements(coordonnees,couleur);
	}
	
	protected abstract void setElements(Coordonnees coordonnees, Couleur couleur);
	
	
	public Element[] getElements() {
		return elements;
	}
	
	public void setPosition(int abscisse, int ordonnee) {
		this.elements[0].setCoordonnees(new Coordonnees(abscisse,ordonnee));
	}
	
	public String toString() {
		StringBuilder chaine1= new StringBuilder(this.getClass().getSimpleName()+" :\n");
		for(int i=0; i<getElements().length;i++) {
			chaine1.append("\t("+getElements()[i].getCoordonnees().getAbscisse()+", "+getElements()[i].getCoordonnees().getOrdonnee()+") - "+ getElements()[i].getCouleur());
			chaine1.append("\n");
		}
		return chaine1.toString();
	}
	
	public Puits getPuits() {
		return puits;
	}
	
	public void setPuits(Puits puits) {
		this.puits=puits;
	}
	
	
    private List<Element> getElementsCopie() {
        List<Element> copie = new ArrayList<>();
        for (Element element : this.elements) {
            copie.add(new Element(new Coordonnees(
                    element.getCoordonnees().getAbscisse(),
                    element.getCoordonnees().getOrdonnee()
            ), element.getCouleur()));
        }
        return copie;
    }
	
	public void deplacerDe(int deltaX, int deltaY) throws BloxException {
		if(deltaX<-1 || deltaX>1 || deltaY<0 || deltaY>1) {
			throw new IllegalArgumentException();
		} 
		
	     
        List<Element> copie = this.getElementsCopie();
      
        for (Element element : copie) element.deplacerDe(deltaX, deltaY);

       
        if (this.puits != null && this.puits.getTas().collision(copie)) {
            throw new BloxException("Collision avec une autre piece", BloxException.BLOX_COLLISION);
        }

       
        if (this.puits != null && this.puits.sortipuits(copie)) {
            throw new BloxException("Sort du puits", BloxException.BLOX_SORTIE_PUITS);
        }

        
        if (this.puits != null && this.puits.sortiFond(copie)) {
            throw new BloxException("Sort du fond", BloxException.BLOX_COLLISION);
        }
			
		this.elements[0].deplacerDe(deltaX, deltaY);
	}
	
	
	public void tourner (boolean sensHoraire) throws BloxException {
		int xref= this.elements[0].getCoordonnees().getAbscisse();
		int yref= this.elements[0].getCoordonnees().getOrdonnee();
		
		  List<Element> copie = this.getElementsCopie();

			for (int i=1; i<=3; i++) {
				int xcopy= copie.get(i).getCoordonnees().getAbscisse();
				int ycopy= copie.get(i).getCoordonnees().getOrdonnee();
				int xtournecopy;
				int ytournecopy;
			// tourner dans le sens des aiguilles d'une montre 
			if(sensHoraire) {
				xtournecopy=xref-(ycopy-yref);
				ytournecopy=yref+(xcopy-xref);
				
			}	
			// tourner dans le sens contraire
			else {
				xtournecopy=xref+(ycopy-yref);
				ytournecopy=yref-(xcopy-xref);
				
			}
			
			copie.get(i).setCoordonnees(new Coordonnees(xtournecopy, ytournecopy));
			
			}
			   
	        if (this.puits != null && this.puits.getTas().collision(copie)) {
	            throw new BloxException("Collision avec un autre élément", BloxException.BLOX_COLLISION);
	        }

	      
	        if (this.puits != null && this.puits.sortipuits(copie)) {
	            throw new BloxException("Sort du puits", BloxException.BLOX_SORTIE_PUITS);
	        }

	       
	        if (this.puits != null && this.puits.sortiFond(copie)) {
	            throw new BloxException("Sort du fond", BloxException.BLOX_COLLISION);
	        }
		  
		
		for (int i=1; i<=3; i++) {
			int x= this.elements[i].getCoordonnees().getAbscisse();
			int y= this.elements[i].getCoordonnees().getOrdonnee();
			int xtourne;
			int ytourne;
		// tourner dans le sens des aiguilles d'une montre 
		if(sensHoraire) {
			xtourne=xref-(y-yref);
			ytourne=yref+(x-xref);
			
		}	
		// tourner dans le sens contraire
		else {
			xtourne=xref+(y-yref);
			ytourne=yref-(x-xref);
			
		}
		this.elements[i].setCoordonnees(new Coordonnees(xtourne,ytourne));
		}
		
		 

		
	}
}
