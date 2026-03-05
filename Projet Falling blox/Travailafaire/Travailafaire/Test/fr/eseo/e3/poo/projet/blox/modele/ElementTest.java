package fr.eseo.e3.poo.projet.blox.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ElementTest {
	
	//test constructors
	
	@Test
	void testConstructeur() {
		Element element1= new Element(new Coordonnees(2,3));
		Element element2= new Element(4,5);
		Element element3= new Element(new Coordonnees(3,3), Couleur.CYAN);
		Element element4= new Element(5,8,Couleur.JAUNE);
		
		assertEquals(element1.getCoordonnees().toString(),"(2, 3)","test coordonnees");
		assertEquals(element1.getCouleur(),Couleur.ROUGE, "Test couleur");
		
		assertEquals(element2.getCoordonnees().toString(),"(4, 5)","test coordonnees");
		assertEquals(element2.getCouleur(),Couleur.ROUGE, "Test couleur");
		
		assertEquals(element3.getCoordonnees().toString(),"(3, 3)","test coordonnees");
		assertEquals(element3.getCouleur(),Couleur.CYAN, "Test couleur");
		
		assertEquals(element4.getCoordonnees().toString(),"(5, 8)","test coordonnees");
		assertEquals(element4.getCouleur(),Couleur.JAUNE, "Test couleur");
		
	}

	@Test
	void testmutateur() {
		Element element3= new Element(new Coordonnees(3,3), Couleur.CYAN);
		element3.setCouleur(Couleur.BLEU);
		element3.setCoordonnees(new Coordonnees(6,0));
		assertEquals(element3.getCoordonnees().toString(),"(6, 0)","test coordonnees");
		assertEquals(element3.getCouleur(),Couleur.BLEU, "Test couleur");
		
	}
	
	@Test 
	void testtoString() {
		Element instance1= new Element(5,8, Couleur.JAUNE);
		assertEquals(instance1.toString(),"(5, 8) - JAUNE","test methode tostring");
	}
	
	@Test 
	void testequals() {
		Element instance1= new Element(new Coordonnees(5,8), Couleur.JAUNE); 
		Element instance2= new Element(new Coordonnees(5,8), Couleur.JAUNE);
		assertTrue(instance1.equals(instance2));
		Element instance3=  new Element(new Coordonnees(5,10), Couleur.JAUNE);
		assertTrue(instance3.equals(instance3));
		Object obj=0;
		assertFalse(instance3.equals(obj));
	}

	@Test
	void testhashcode() {
		Element instance1= new Element(new Coordonnees(5,8), Couleur.JAUNE); 
		Element instance2= new Element(new Coordonnees(5,8), Couleur.JAUNE);
		assertTrue(instance1.hashCode()==instance2.hashCode());
	}
	
	@Test 
	void testDeplacerDe() {
		Element instance1= new Element(new Coordonnees(5,8), Couleur.JAUNE);
		instance1.deplacerDe(1, 1);
		assertEquals(instance1.getCoordonnees().getAbscisse(), 6);
		assertEquals(instance1.getCoordonnees().getOrdonnee(), 9);
	}
}
