package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.paint.Color;

public enum GraphicPathState {
	DEFAULT(Color.BLACK),
	HAS_FOCUS(Color.GREEN),
	HAS_FOCUS_MODIFIED(Color.DARKGREEN);
	
	
	private Color color;
	private double nb;
	
	GraphicPathState(Color color){
		this.color = color;
		this.nb = 1;
	}
	
	public Color getColor() {
		return this.color;
	}
	
	public Double getNb() {
		return this.nb;
	}
}
