package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CouleurTest {

	@Test
	void testCouleur() {
		assertEquals(java.awt.Color.BLUE, Couleur.BLEU.getCouleurPourAffichage());
		
		
	}

}
