package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.paint.Color;

public enum GraphicPlaceState {
	
	
	IS_DEFAULT,
	IS_END,
	IS_START,
	IS_DEFEAT,
	DIJKSTRA_OVER,
	DIJKSTRA_VISITED,
	DIJKSTRA_UNVISITED,
	DIJKSTRA_CURRENT,
	DIJKSTRA_MODIFIED;
	
	private Color color;
	private Double nb;
	
	public Color getColor() {
		return color;
	}
	public Double getNb() {
		return nb;
	}
	
}
