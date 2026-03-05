package fr.eseo.e3.poo.projet.blox.modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;



public class Tas {
		private java.util.List<Element> elements;
		private Puits puits;
		
		public Tas(Puits puits) {
			this(puits,0,0);
		
		}
		
		public Tas(Puits puits, int nbElements) {
			this.puits=puits;	
			this.elements= new ArrayList<Element>();
			int n=nbElements/this.puits.getLargeur()+1;
			this.construireTas(nbElements,n, new Random());
		}
		
		public Tas(Puits puits, int nbElements, int nbLignes) {
			this.puits=puits;
			this.elements= new ArrayList<Element>();
			this.construireTas(nbElements,nbLignes, new Random());
		}
		
		public Tas(Puits puits, int nbElements, int nbLignes, java.util.Random rand) {
			this.puits=puits;
			this.elements= new ArrayList<Element>();
			this.construireTas(nbElements,nbLignes,rand);
	
		}
		
		public Puits getPuits() {
			return puits;
		}
		
		public List<Element> getElements() {
			return elements;
		}
		
		private void construireTas(int nbElements, int nbLignes, java.util.Random rand) {
			if(nbElements!=0 && nbElements>= this.puits.getLargeur()*nbLignes) {
				throw new IllegalArgumentException();
			} else {
				int nbElementsplaces=0;
				while(nbElementsplaces<nbElements){
					int ordon= this.puits.getProfondeur()- (rand.nextInt(nbLignes)+1);
					int absci= rand.nextInt(this.puits.getLargeur());
					
					if(!(this.elementExists(absci, ordon))) {
						Couleur[] couleur= {Couleur.ROUGE,Couleur.ORANGE,Couleur.BLEU,Couleur.VERT,Couleur.JAUNE,Couleur.CYAN,Couleur.VIOLET};
						int indiceCouleur= rand.nextInt(7);
						elements.add(new Element(new Coordonnees(absci,ordon), couleur[indiceCouleur]));
						nbElementsplaces++;
					}
				}
				
			}
		}
		
		public boolean elementExists(int abc, int ord) {
			for(int i=0; i<this.elements.size();i++) {
				if(this.elements.get(i).getCoordonnees().equals(new Coordonnees (abc,ord))) {
					return true;
			}
			}
				return false;
		}
		
		   public boolean collision(List<Element> elements) {
		        for (Element elemTas : this.elements) {
		            for (Element element : elements) {
		                if (elemTas.collision(element)) return true;
		            }
		        }
		        return false;
		    
	    }
		   
		
		   public void ajouterElements(Piece piece) {
			   for(int i=0; i<piece.getElements().length;i++) {
				   this.elements.add(piece.getElements()[i]);
			   }
		   }

		
}
