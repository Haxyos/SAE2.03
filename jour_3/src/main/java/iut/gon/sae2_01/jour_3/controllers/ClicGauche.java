package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;

public class ClicGauche implements CenterMouseEvent{

	private double posXSouris;
	private double posYSouris;
	
	@Override
	public void mousePressed(MouseEvent evt) {
		posXSouris = evt.getX();
		posYSouris = evt.getY();
	}

	@Override
	public void mouseDragged(MouseEvent evt) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent evt) {
		// TODO Auto-generated method stub
		
	}

}
