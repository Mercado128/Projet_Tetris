package fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.Puits;

public class ITetrominoTest {

	//test constructor
		@Test
		void test() {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			assertEquals(piece1.getElements()[3].getCouleur(),Couleur.JAUNE);
			assertEquals(piece1.getElements()[3].getCoordonnees().toString(),"(2, 10)");
			
		}
		
		//test setElement	
		@Test 
		void testsetElement() {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			piece1.setElements(new Coordonnees(5,8), Couleur.JAUNE);
			assertEquals(piece1.getElements()[3].getCoordonnees().toString(),"(5, 9)");
			assertEquals(piece1.getElements()[3].getCouleur(),Couleur.JAUNE );
		}
		
		//test tostring
		@Test 
		void testtoString() {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			assertEquals(piece1.toString(), "ITetromino :\n"+ "\t(2, 9) - JAUNE\n"+ "\t(2, 7) - JAUNE\n"+ "\t(2, 8) - JAUNE\n"+ "\t(2, 10) - JAUNE\n");
		}
		
		//test tostring
		@Test 
		void testsetposition() {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			piece1.setPosition(1, 3);
			assertEquals(piece1.toString(), "ITetromino :\n"+ "\t(1, 3) - JAUNE\n"+ "\t(1, 1) - JAUNE\n"+ "\t(1, 2) - JAUNE\n"+ "\t(1, 4) - JAUNE\n");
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
		void testposition() {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			piece1.setPosition(2, 3);;
			assertEquals(piece1.getElements()[0].getCoordonnees().getAbscisse(), 2);
			assertEquals(piece1.getElements()[0].getCoordonnees().getOrdonnee(), 3);
			
		}
		
		@Test 
		void testdeplacer() throws BloxException {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			piece1.deplacerDe(1, 1);
			assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 3);
			assertEquals(piece1.getElements()[1].getCoordonnees().getOrdonnee(), 8);
			
		}
		
		@Test 
		void testRotation() throws BloxException {
			ITetromino piece1= new ITetromino(new Coordonnees (2,9), Couleur.JAUNE);
			piece1.tourner(true);
			assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 4);
			assertEquals(piece1.getElements()[1].getCoordonnees().getOrdonnee(), 9);
			piece1.tourner(false);
			assertEquals(piece1.getElements()[1].getCoordonnees().getAbscisse(), 2);
			assertEquals(piece1.getElements()[1].getCoordonnees().getOrdonnee(), 7);
			
		}
		
}
