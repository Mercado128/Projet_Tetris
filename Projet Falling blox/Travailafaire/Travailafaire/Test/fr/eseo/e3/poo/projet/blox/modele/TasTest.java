package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.Test;

public class TasTest {

	@Test
	void testconstructeur() {
		Puits puit1= new Puits();
		Puits puit2= new Puits(6, 20);
		Tas tas1= new Tas(puit1);
		assertEquals(0, tas1.getElements().size());
		
		Tas tas2= new Tas(puit1, 2);
		assertEquals(2, tas2.getElements().size());
		
		Tas tas3= new Tas(puit1,4,4);
		assertEquals(4,tas3.getElements().size());
		
		Tas tas4= new Tas(puit2,6,7,new Random());
		assertEquals(6,tas4.getElements().size());
		
		
	}
	
	@Test 
	void getPuits() {
		Puits puit2= new Puits(6, 20);
		Tas tas= new Tas(puit2,7);
		Tas tas4= new Tas(puit2,6,7,new Random());
		assertEquals(20,tas.getPuits().getProfondeur());
		assertEquals(6,tas.getPuits().getLargeur());
		assertEquals(20,tas4.getPuits().getProfondeur());
		assertEquals(6,tas4.getPuits().getLargeur());
	}
	
	

}
