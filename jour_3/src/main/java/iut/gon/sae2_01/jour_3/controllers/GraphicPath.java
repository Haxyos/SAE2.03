package iut.gon.sae2_01.jour_3.controllers;

import app.model.map.Path;
import javafx.scene.shape.Line;

public class GraphicPath extends Line{
	
	private Path path;
	
	public GraphicPath(GraphicPlace placeDebut, GraphicPlace placeFin) {
		super(placeDebut.getCenterX(), placeDebut.getCenterY(), placeFin.getCenterX(), placeFin.getCenterY());
		
	}
	
}
