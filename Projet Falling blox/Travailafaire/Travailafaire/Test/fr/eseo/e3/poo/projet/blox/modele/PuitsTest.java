package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.ITetromino;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.OTetromino;

public class PuitsTest {

	
	@Test
	void testconstructeur() {
		Puits puit1= new Puits();
		Puits puit2= new Puits(6, 20);
		
		assertEquals(puit1.getLargeur(), 15);
		assertEquals(puit1.getProfondeur(), 25);
		assertEquals(puit2.getLargeur(),6);
		assertEquals(puit2.getProfondeur(),20);
		
	}
	
	
	@Test
	void testsetpiecesuivante() {
		Piece piece=new OTetromino(new Coordonnees(5,8), Couleur.BLEU);
		Puits puit2= new Puits(6, 20);
		puit2.setPieceSuivante(piece);
		assertEquals(puit2.getPieceSuivante(),piece);
		assertEquals(puit2.getPieceActuelle(),null);
		
		Piece piece2=new OTetromino(new Coordonnees(7,6), Couleur.JAUNE);
		puit2.setPieceSuivante(piece2);
		assertEquals(puit2.getPieceSuivante(),piece2);
		assertEquals(puit2.getPieceActuelle(),piece);
	}
	
	@Test 
	void testmutateur() {
		Puits puit1= new Puits();
		puit1.setLargeur(8);
		puit1.setProfondeur(16);
		
		assertEquals(puit1.getLargeur(), 8);
		assertEquals(puit1.getProfondeur(), 16);
		
	}
	
	@Test 
	void testtoString() {
		Puits puit2= new Puits(6, 20);
		assertEquals(puit2.toString(),"Puits : Dimension 6 x 20\n"+"Piece Actuelle : <aucune>\n"+"Piece Suivante : <aucune>\n");
		puit2.setPieceSuivante(new OTetromino(new Coordonnees(7,6), Couleur.JAUNE));
		puit2.setPieceSuivante(new ITetromino(new Coordonnees(9,6), Couleur.BLEU));
		assertEquals(puit2.toString(),"Puits : Dimension 6 x 20\n"+"Piece Actuelle : "+puit2.getPieceActuelle().toString()+"Piece Suivante : "+puit2.getPieceSuivante().toString());
	}

}
