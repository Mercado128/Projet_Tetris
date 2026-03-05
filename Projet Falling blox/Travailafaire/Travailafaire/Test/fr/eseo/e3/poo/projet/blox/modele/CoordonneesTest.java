package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CoordonneesTest {

	
		//test constructor
	@Test
	void testconstructeur() {
		Coordonnees instance1= new Coordonnees(2,3);
		instance1.setAbscisse(4);
		assertEquals(instance1.getAbscisse(),4,"test accesseur abscisse");
		instance1.setOrdonnee(7);
		assertEquals(instance1.getOrdonnee(),7,"test accesseur ordonnee"); 
		
	}
	
	
		
		//test tostring
		@Test
		void tostring() {
			Coordonnees instance1= new Coordonnees(2,3);
			assertEquals(instance1.toString(),"(2, 3)","test methode tostring");
		}
		
		//test methode equals
		@Test 
		void testequals() {
			Coordonnees instance1= new Coordonnees(2,3);
			Coordonnees instance2= new Coordonnees(2,3);
			assertTrue(instance1.equals(instance2));
			Coordonnees instance3= new Coordonnees(4,9);
			assertTrue(instance3.equals(instance3));
			Object obj=0;
			assertFalse(instance3.equals(obj));
		}
		
		
		@Test
		void testhashcode() {
			Coordonnees instance1= new Coordonnees(2,3);
			Coordonnees instance2= new Coordonnees(2,3);
			assertTrue(instance1.hashCode()==instance2.hashCode());
		}
		
		
	

}
