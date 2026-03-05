package fr.eseo.e3.poo.projet.blox.modele;

import java.beans.PropertyChangeSupport;
import java.util.List;

import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.UsineDePiece;


public class Puits {
	public static final int LARGEUR_PAR_DEFAUT=15;
	public static final int PROFONDEUR_PAR_DEFAUT=25;
	public static final String MODIFICATION_PIECE_ACTUELLE="piece actuelle modifié";
	public static final String MODIFICATION_PIECE_SUIVANTE="piece suivante modifié";
	private PropertyChangeSupport pcs;
	
	private int largeur;
	private int profondeur;
	
	private Piece pieceActuelle;
	private Piece pieceSuivante;
	
	private Tas tas;
	
	public Puits() {
		this.largeur=LARGEUR_PAR_DEFAUT;
		this.profondeur=PROFONDEUR_PAR_DEFAUT;
		pcs= new PropertyChangeSupport(this); 
		tas= new Tas(this);
	}
	
	public Puits(int largeur, int profondeur) {
		if(largeur>15 || largeur<5|| profondeur<15 || profondeur>25) {
			throw new IllegalArgumentException();
		} 
		this.largeur=largeur;
		this.profondeur=profondeur;
		pcs= new PropertyChangeSupport(this); 
		tas= new Tas(this);
	}
	
	
	public Puits(int largeur, int profondeur, int nbElements, int nbLignes) {
		if(largeur>15 || largeur<5|| profondeur<15 || profondeur>25) {
			throw new IllegalArgumentException();
		} 
		this.largeur=largeur;
		this.profondeur=profondeur;
		pcs= new PropertyChangeSupport(this); 
		tas= new Tas(this,nbElements, nbLignes);
	}
	public Piece getPieceActuelle() {
		return pieceActuelle;
	}
	
	public Piece getPieceSuivante() {
		return pieceSuivante;
	}
	
	public int getLargeur() {
		return largeur;
	}
	
	public int getProfondeur() {
		return profondeur;
	}
	
	public void setPieceSuivante(Piece piece) {
				if(this.pieceSuivante!=null) {
			Piece anciennePieceActuelle=this.pieceActuelle;
			this.pieceActuelle=this.pieceSuivante;
			this.pieceActuelle.setPosition(largeur/2, -4);
			pcs.firePropertyChange(MODIFICATION_PIECE_ACTUELLE,anciennePieceActuelle, this.pieceActuelle);
			
		} 
		Piece anciennePieceSuivante=this.pieceSuivante;
		this.pieceSuivante=piece;
		pcs.firePropertyChange(MODIFICATION_PIECE_SUIVANTE,anciennePieceSuivante, this.pieceSuivante);
		
	}
	
	public void deplacerPieceDroite() {
        if (pieceActuelle != null) {
            boolean deplacement = true;
            for (int i=0; i<4;i++) {
                if (pieceActuelle.getElements()[i].getCoordonnees().getAbscisse() + 1 >= largeur) {
                    deplacement = false;
                    break;
                }
            }
            if (deplacement) {
                for (int i=0; i<4;i++) {
                	pieceActuelle.getElements()[i].setCoordonnees(new Coordonnees(pieceActuelle.getElements()[i].getCoordonnees().getAbscisse() + 1,pieceActuelle.getElements()[i].getCoordonnees().getOrdonnee() ));
                }
            }
        }
    }
	
	
	   public void deplacerPieceGauche() {
	        if (pieceActuelle != null) {
	            boolean deplacement = true;
	            for (int i=0; i<4;i++) {
	                if (pieceActuelle.getElements()[i].getCoordonnees().getAbscisse() - 1 < 0) {
	                	deplacement = false;
	                    break;
	                }
	            }
	            if (deplacement) {
	                for (int i=0; i<4;i++) {
	                	pieceActuelle.getElements()[i].setCoordonnees(new Coordonnees(
	                			pieceActuelle.getElements()[i].getCoordonnees().getAbscisse() - 1,
	                			pieceActuelle.getElements()[i].getCoordonnees().getOrdonnee()
	                    ));
	                }
	            }
	        }
	    }
	
	public void setLargeur(int largeur) {
		if(largeur>15 || largeur<5) {
			throw new IllegalArgumentException();
		} else {
		this.largeur=largeur;}
	}
	
	public void setProfondeur(int profondeur) {
		if(profondeur<15 || profondeur>25) {
			throw new IllegalArgumentException();
		} else {
		this.profondeur=profondeur;}
	}
	
	public String toString() {
		StringBuilder chaine1= new StringBuilder("Puits : Dimension "+getLargeur()+ " x "+ getProfondeur()+"\n");
		if(this.pieceActuelle==null) {
			chaine1.append("Piece Actuelle : <aucune>\n");
		} else {
			chaine1.append("Piece Actuelle : "+getPieceActuelle().toString());
		}
		if(this.pieceSuivante==null) {
			chaine1.append("Piece Suivante : <aucune>\n");
		} else {
			chaine1.append("Piece Suivante : "+getPieceSuivante().toString());
		}
		
		return chaine1.toString();
	}
	
	public Tas getTas() {
		return tas;
	}
	
	public void setTas(Tas tas) {
		this.tas=tas;
	}
	
	   public boolean sortipuits(List<Element> elements) {
	        for (Element element : elements) {
	            if (element.getCoordonnees().getAbscisse()<0 || element.getCoordonnees().getAbscisse()>=this.getLargeur())
	                return true;
	        }

	        return false;
	    }

	    public boolean sortiFond(List<Element> elements) {
	      
	        for (Element element : elements) {
	            if (element.getCoordonnees().getOrdonnee() >= this.getProfondeur()) return true;
	        }

	        return false;
	    }
	    
	    private void gererCollision() {
	    	this.tas.ajouterElements(pieceActuelle);
	    	UsineDePiece.setMode(UsineDePiece.ALEATOIRE_COMPLET);
	    	this.pieceSuivante=UsineDePiece.genererTetromino();
	    }
	    
	    public void gravite() {
	    	try {
	            this.pieceActuelle.deplacerDe(0, 1);
	        }
	        catch (BloxException exception) {
	            if (exception.getType() == BloxException.BLOX_COLLISION) {
	            	this.gererCollision();
	            }
	            else 
	            	throw new RuntimeException(exception);
	        }
	    	    
	    }
	
	public void addPropertyChangeListener (java.beans.PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}
	
	public void removePropertyChangeListener(java.beans.PropertyChangeListener listener) {
		pcs.removePropertyChangeListener(listener);
	}
	
}
