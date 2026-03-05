package fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Puits;

public class OTetrominoTest {

	//test constructeur
	@Test
	void testconstructeur() {
		OTetromino instance1= new OTetromino(new Coordonnees (5,8), Couleur.BLEU );
		assertEquals(instance1.getElements().length,4 );
		assertEquals(instance1.getElements()[1].getCouleur(),Couleur.BLEU);
		assertEquals(instance1.getElements()[0].getCoordonnees().toString(),"(5, 8)" );
		
	}
	
	//test setElement
	@Test 
	void testsetElement() {
		OTetromino instance1= new OTetromino(new Coordonnees (5,8), Couleur.BLEU );
		instance1.setElements(new Coordonnees(5,8), Couleur.JAUNE);
		assertEquals(instance1.getElements()[3].getCoordonnees().toString(),"(6, 7)" );
		assertEquals(instance1.getElements()[3].getCouleur(),Couleur.JAUNE );
	}
	
	
	
	//test tostring
	@Test 
	void testtoString() {
		OTetromino instance1= new OTetromino(new Coordonnees (6,5), Couleur.CYAN );
		assertEquals(instance1.toString(), "OTetromino :\n"+ "\t(6, 5) - CYAN\n"+ "\t(7, 5) - CYAN\n"+ "\t(6, 4) - CYAN\n"+ "\t(7, 4) - CYAN\n");
	}
	
	@Test 
	void testpuit() {
		Puits puit= new Puits(9, 18);
		assertEquals(puit.getLargeur(), 9);
		assertEquals(puit.getProfondeur(), 18);
		puit.setLargeur(10);
		assertEquals(puit.getLargeur(),10);
		
	} 
	
	@Test 
	void testdeplacer() throws BloxException {
		OTetromino piece1= new OTetromino(new Coordonnees (2,9), Couleur.JAUNE);
		piece1.deplacerDe(1, 1);
		assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 4);
		assertEquals(piece1.getElements()[1].getCoordonnees().getOrdonnee(), 10);
		
	}
	
	@Test 
	void testposition() {
		OTetromino piece1= new OTetromino(new Coordonnees (2,9), Couleur.JAUNE);
		piece1.setPosition(2, 3);;
		assertEquals(piece1.getElements()[0].getCoordonnees().getAbscisse(), 2);
		assertEquals(piece1.getElements()[0].getCoordonnees().getOrdonnee(), 3);
		
	}
	
	@Test 
	void testRotation() throws BloxException {
		OTetromino piece1= new OTetromino(new Coordonnees (2,9), Couleur.JAUNE);
		piece1.tourner(true);
		assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 3);
		piece1.tourner(false);
		assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 3);
		ITetromino piece2= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
		piece2.tourner(true);
		assertEquals(piece2.getElements()[1].getCoordonnees().getAbscisse(), 4);
		assertEquals(piece2.getElements()[1].getCoordonnees().getOrdonnee(), 9);
	}
	
}
