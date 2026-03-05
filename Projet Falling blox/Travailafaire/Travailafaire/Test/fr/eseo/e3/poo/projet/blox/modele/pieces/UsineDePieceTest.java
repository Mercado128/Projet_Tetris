package fr.eseo.e3.poo.projet.blox.modele.pieces;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.ITetromino;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.OTetromino;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.Tetromino;

public class UsineDePieceTest {

	@Test
	void testmode0() {
		UsineDePiece.setMode(UsineDePiece.ALEATOIRE_COMPLET);
		assertTrue(UsineDePiece.genererTetromino() instanceof Tetromino);
		
	}
	
	@Test
	void testmode1() {
		UsineDePiece.setMode(UsineDePiece.CYCLIC);
		Tetromino tetromino1= UsineDePiece.genererTetromino();
		Tetromino tetromino2= UsineDePiece.genererTetromino();
		assertTrue(tetromino1 instanceof OTetromino);
		assertTrue(tetromino2 instanceof ITetromino);
	}
	
	@Test
	void testmode2() {
		UsineDePiece.setMode(UsineDePiece.ALEATOIRE_PIECE);
		assertTrue(UsineDePiece.genererTetromino() instanceof Tetromino);
	}
	
	
	@Test
	void testmodedefaut() {
		assertTrue(UsineDePiece.genererTetromino() instanceof Tetromino);
	}
}
