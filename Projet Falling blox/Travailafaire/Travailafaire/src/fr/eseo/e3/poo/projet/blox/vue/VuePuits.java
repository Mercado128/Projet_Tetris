package fr.eseo.e3.poo.projet.blox.vue;

import java.awt.Dimension;
import fr.eseo.e3.poo.projet.blox.controleur.PieceDeplacement;
import fr.eseo.e3.poo.projet.blox.controleur.PieceRotation;

import java.awt.Graphics;
import java.awt.Graphics2D;

import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.Piece;

public class VuePuits extends javax.swing.JPanel implements java.beans.PropertyChangeListener{
		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

		public static final int TAILLE_PAR_DEFAUT = 10;
		
		private Puits puits;
		private int taille;
		private PieceDeplacement piecedeplacemnt;
		private PieceRotation piecerotation;
		private final VueTas vueTas;
		private VuePiece vuePiece;
		
		
		public VuePuits(Puits puits) {
			this.puits=puits;
			this.taille=TAILLE_PAR_DEFAUT;
			this.vuePiece=null;
			this.puits.addPropertyChangeListener(this);
			this.piecedeplacemnt= new PieceDeplacement(this);
			this.piecerotation= new PieceRotation(this);
			this.vueTas= new VueTas(this);
			
			super.setPreferredSize(new Dimension(TAILLE_PAR_DEFAUT*puits.getLargeur(),TAILLE_PAR_DEFAUT*puits.getProfondeur()));
			setBackground(java.awt.Color.WHITE);
			
			
		
		}
		
		public VuePuits(Puits puits, int taille) {
	
			this.puits=puits;
			this.taille=taille;
			this.vuePiece=null;
			this.puits.addPropertyChangeListener(this);
			this.piecedeplacemnt= new PieceDeplacement(this);
			this.piecerotation= new PieceRotation(this);
			this.vueTas= new VueTas(this);
			super.setPreferredSize(new Dimension(taille*puits.getLargeur(),taille*puits.getProfondeur()));
			setBackground(java.awt.Color.WHITE);
		}
		
		public Puits getPuits() {
			return puits;
		}
		
		public int getTaille() {
			return taille;
		}
		
		public VuePiece getVuePiece() {
			return vuePiece;
		}
		
		public void setPuits(Puits puits) {
			 this.removeMouseMotionListener(piecedeplacemnt);
			 this.removeMouseWheelListener(piecedeplacemnt);
			 this.removeMouseListener(piecedeplacemnt);
			 this.removeMouseListener(piecerotation);
			this.puits.removePropertyChangeListener(this);
			this.puits=puits;
			this.puits.addPropertyChangeListener(this);
			super.setPreferredSize(new Dimension(taille*puits.getLargeur(),taille*puits.getProfondeur()));
			 piecedeplacemnt = new PieceDeplacement(this);
			 this.piecerotation= new PieceRotation(this);
			
			 revalidate();
			 repaint();
		}
		
		public void setTaille(int taille) {
			
			this.taille=taille;
			super.setPreferredSize(new Dimension(taille*puits.getLargeur(),taille*puits.getProfondeur()));}
		
		
		private void setVuePiece(VuePiece vuepiece) {
			this.vuePiece=vuepiece;
			repaint();
		}
		
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			Graphics2D g2D = (Graphics2D) g.create();
			g2D.setColor(java.awt.Color.LIGHT_GRAY);
			
			int nbrelignev=puits.getProfondeur();
			int nbreligneh=puits.getLargeur();
			//lignes verticales
			for(int i=0; i<=nbreligneh; i++) {
				g2D.drawLine(i*taille, 0, i*taille, nbrelignev*taille);
			} 
			
			//lignes horizontales 
			for(int j=0; j<=nbrelignev; j++) {
				g2D.drawLine(0,j*taille , nbreligneh*taille,j*taille);
			} 
			
			if(vuePiece!=null) {
		
			vuePiece.afficherPiece(g2D);
			
			}
			if(vueTas!=null) {
				vueTas.afficher(g2D);
			}
			g2D.dispose();
		
			}
		
		@Override
		public void propertyChange (java.beans.PropertyChangeEvent event) {
			if(event.getPropertyName().equals(Puits.MODIFICATION_PIECE_ACTUELLE)) {
				Piece piece= (Piece) event.getNewValue();
				this.setVuePiece(new VuePiece(piece,this.taille));
			}
		}
		
		public VueTas getVueTas() {
			return vueTas;
		}
}
