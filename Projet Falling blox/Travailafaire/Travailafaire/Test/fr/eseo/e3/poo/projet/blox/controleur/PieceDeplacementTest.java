package fr.eseo.e3.poo.projet.blox.controleur;



import javax.swing.JFrame;
import javax.swing.SwingUtilities;



import fr.eseo.e3.poo.projet.blox.modele.Puits;
import fr.eseo.e3.poo.projet.blox.modele.pieces.UsineDePiece;
import fr.eseo.e3.poo.projet.blox.modele.pieces.tetrominos.Tetromino;
import fr.eseo.e3.poo.projet.blox.vue.VuePuits;


public class PieceDeplacementTest {

	 private void testPieceDeplacement() {
	        // Create puits
		 JFrame fenetre= new JFrame("piecedeplacement"); 
			Puits puits= new Puits();
			VuePuits instance1= new VuePuits(puits);
			Tetromino piece1= UsineDePiece.genererTetromino();
			Tetromino piece2= UsineDePiece.genererTetromino();
			puits.setPieceSuivante(piece1);
			puits.setPieceSuivante(piece2);
			fenetre.add(instance1);
			fenetre.pack();
			fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			fenetre.setSize(400, 400);  
			fenetre.setLocationRelativeTo(null);  
			fenetre.setVisible(true); }

	public static void main (String[] args) {
		SwingUtilities.invokeLater(new Runnable () {
		@Override
		public void run() {
			new PieceDeplacementTest().testPieceDeplacement();
		}
		});
		}
}
