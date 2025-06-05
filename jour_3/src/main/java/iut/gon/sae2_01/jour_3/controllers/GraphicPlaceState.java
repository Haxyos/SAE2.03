package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.paint.Color;

public enum GraphicPlaceState {
	
	
	IS_DEFAULT(Color.GRAY),
	IS_END(Color.GREEN),
	IS_START(Color.BLUE),
	IS_DEFEAT(Color.BLACK),
	DIJKSTRA_OVER(Color.DARKGRAY),
	DIJKSTRA_VISITED(Color.LIGHTGRAY),
	DIJKSTRA_UNVISITED(Color.RED),
	DIJKSTRA_CURRENT(Color.CYAN),
	DIJKSTRA_MODIFIED(Color.GREEN);
	
	private Color color;
	private Double nb;
	
	public Color getColor() {
		return color;
	}
	public Double getNb() {
		return nb;
	}
	
	GraphicPlaceState(Color color){
		this.color = color;
		this.nb = (double) 1;
	}
	
}
