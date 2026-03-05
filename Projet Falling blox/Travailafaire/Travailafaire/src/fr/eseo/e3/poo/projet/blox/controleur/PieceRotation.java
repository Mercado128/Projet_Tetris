package fr.eseo.e3.poo.projet.blox.controleur;

import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

import fr.eseo.e3.poo.projet.blox.modele.BloxException;
import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;

public class PieceRotation extends java.awt.event.MouseAdapter{
	private VuePuits vuePuits;
	private Puits puits;
	
	
	public PieceRotation (VuePuits vuepuits) {
		this.vuePuits=vuepuits;
		this.puits= vuepuits.getPuits();
		this.vuePuits.addMouseListener(this);
	}
	
	public void mouseClicked (MouseEvent event) {
		if(SwingUtilities.isLeftMouseButton(event)) {
			try {
				this.puits.getPieceActuelle().tourner(false);
			} catch (BloxException e) {
				 throw new RuntimeException(e);
			}
		}
		
		if(SwingUtilities.isRightMouseButton(event)) {
			try {
				this.puits.getPieceActuelle().tourner(true);
			} catch (BloxException e) {
				 throw new RuntimeException(e);
			}
		}
	}
}
