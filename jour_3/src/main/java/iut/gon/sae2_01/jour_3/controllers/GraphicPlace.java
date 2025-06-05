package iut.gon.sae2_01.jour_3.controllers;

import app.model.map.Place;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.shape.Circle;

public class GraphicPlace extends Circle{
	
	private Place place;
	private SimpleObjectProperty<GraphicPlaceState> etat;
	
	public GraphicPlace(Place place,SimpleObjectProperty<GraphicPlaceState> etat) {
		super();
		this.place = place;
		this.etat = etat;
		this.fillProperty().set(etat.getValue().getColor());
		
	}
}
