package fr.eseo.e3.poo.projet.blox.vue;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Dimension;

import org.junit.jupiter.api.Test;



import fr.eseo.e3.poo.projet.blox.modele.Puits;


public class VuePuitsTest {

	@Test
	void testcontructeur() {
		VuePuits instance= new VuePuits(new Puits());
		assertEquals(instance.getPuits().getLargeur(), 15);
		assertEquals(instance.getPuits().getProfondeur(), 25);
		assertEquals(instance.getTaille(), 10);
		assertEquals(instance.getPreferredSize(), new Dimension(150,250));
		
		VuePuits instance1= new VuePuits(new Puits(8, 18),25);
		assertEquals(instance1.getPuits().getLargeur(), 8);
		assertEquals(instance1.getPuits().getProfondeur(), 18);
		assertEquals(instance1.getTaille(), 25);
		
		
	}
	
	@Test 
	void testMutateur() {
		VuePuits instance1= new VuePuits(new Puits(8, 18),7);
		instance1.setPuits(new Puits());
		instance1.setTaille(10);
		assertEquals(instance1.getPuits().getLargeur(), 15);
		assertEquals(instance1.getTaille(), 10);
	}
	

	
	
	
	
	

}
