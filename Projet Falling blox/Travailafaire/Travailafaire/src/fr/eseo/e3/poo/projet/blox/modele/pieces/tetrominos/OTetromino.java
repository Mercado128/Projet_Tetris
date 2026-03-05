package fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Element;

public class OTetromino extends Tetromino {
		
	
	public OTetromino(Coordonnees coordonnees, Couleur couleur) {
		super(coordonnees, couleur);
		
	}
	
	
	
	protected void setElements(Coordonnees coordonnees, Couleur couleur) {
		getElements()[0]= new Element(coordonnees,couleur);		
		getElements()[1]=new Element(new Coordonnees(coordonnees.getAbscisse()+1,coordonnees.getOrdonnee()),couleur);
		getElements()[2]=new Element(new Coordonnees(coordonnees.getAbscisse(),coordonnees.getOrdonnee()-1),couleur);
		getElements()[3]=new Element(new Coordonnees(coordonnees.getAbscisse()+1,coordonnees.getOrdonnee()-1),couleur);
			}
	
	public void setPosition(int abscisse, int ordonnee) {
		super.setPosition(abscisse, ordonnee);
		getElements()[1].setCoordonnees(new Coordonnees(abscisse+1,ordonnee));
		getElements()[2].setCoordonnees(new Coordonnees(abscisse,ordonnee-1));
		getElements()[3].setCoordonnees(new Coordonnees(abscisse+1,ordonnee-1));
	}
	
	
	
	public String toString() {
		return super.toString();
	}
	
	public void deplacerDe(int deltaX, int deltaY) throws BloxException {
		super.deplacerDe(deltaX, deltaY);
		if(deltaX<-1 || deltaX>1 || deltaY<0 || deltaY>1) {
			throw new IllegalArgumentException();
		} else {
		getElements()[1].deplacerDe(deltaX, deltaY);
		getElements()[2].deplacerDe(deltaX, deltaY);
		getElements()[3].deplacerDe(deltaX, deltaY);}
	}
	
	
	public void tourner (boolean sensHoraire) throws BloxException {
		if(!(this instanceof OTetromino)) {
		super.tourner(sensHoraire); }
	}

}
