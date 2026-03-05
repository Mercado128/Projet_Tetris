package fr.eseo.e3.poo.projet.blox.modele.pieces;

import java.util.Random;

import fr.eseo.e3.poo.projet.blox.modele.Coordonnees;
import fr.eseo.e3.poo.projet.blox.modele.Couleur;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.ITetromino;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.OTetromino;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.Tetromino;

public class UsineDePiece {
	public static final int ALEATOIRE_COMPLET=0;
	public static final int CYCLIC=1;
	public static final int ALEATOIRE_PIECE=2;
	
	
	static int mode;
	
	private UsineDePiece() {
		
	}
	
	public static void setMode(int mode) {
		
		if(mode==0) {
			UsineDePiece.mode=ALEATOIRE_COMPLET;
		} else
		if(mode==1) {
			UsineDePiece.mode=CYCLIC;
		} else
		if(mode==2) {
			UsineDePiece.mode=ALEATOIRE_PIECE;
		} else {
			throw new Error("Mode invalide");
		}
	}
	static int indicecourant=-1;
	public static Tetromino genererTetromino() {
		
		//MODE ALEATOIRE COMPLET
		Couleur[] couleur= {Couleur.ROUGE,Couleur.ORANGE,Couleur.BLEU,Couleur.VERT,Couleur.JAUNE,Couleur.CYAN,Couleur.VIOLET};
		Random random= new Random();
		int i= random.nextInt(7);
		Tetromino[] Tetrominocomplet= {new OTetromino(new Coordonnees(2,3), couleur[i]),new ITetromino(new Coordonnees(2,3), couleur[i])};
		int j= random.nextInt(2);
		if(UsineDePiece.mode==ALEATOIRE_COMPLET) {
			return Tetrominocomplet[j];
		}
		
		//MODE TYPE ALEATOIRE
		Tetromino[] Tetrominotype= {new OTetromino(new Coordonnees(2,3),Couleur.ROUGE),new ITetromino(new Coordonnees(2,3), Couleur.ORANGE)};
		if(UsineDePiece.mode==ALEATOIRE_PIECE) {
			return Tetrominotype[j];
		}
		
		//MODE CYCLIC
		Tetromino[] Tetrominocyclic= {new OTetromino(new Coordonnees(2,3),Couleur.ROUGE),new ITetromino(new Coordonnees(2,3), Couleur.ORANGE)};
	
		if(UsineDePiece.mode==CYCLIC) {
			indicecourant= (indicecourant+1)%2;
			return Tetrominocyclic[indicecourant];
		}
		return Tetrominotype[j];
	}
	
	
	
	
	
	
	
}
