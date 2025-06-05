package iut.gon.sae2_01.jour_3.controllers;

import java.awt.Label;
import java.util.Random;

import app.model.map.Place;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

public class GraphicPlace extends Circle{
	
	
	private CentralController controller;
	private Place place;
	private SimpleObjectProperty<GraphicPlaceState> etat;
	private Label label;
	
	public GraphicPlace(Place place) {
		super(new Random().nextDouble(0,1500), new Random().nextDouble(0,1500), 30);
		this.place = place;
		this.etat = new SimpleObjectProperty<GraphicPlaceState>(GraphicPlaceState.IS_DEFAULT);
		this.fillProperty().set(etat.getValue().getColor());
		this.strokeWidthProperty().set(1);
		if (!controller.getMainController().djikstraEnCours()) {
			this.label.setText(place.getId()+"");
		}
		//this.strokeWidthProperty().bind(Bindings.when(controller.getMainController().placeSelec == place));
	}
	
	public void setPlace(Place place) {
		this.place = place;
	}
	
	public Place getPlace() {
		return this.place;
	}
	public void setCentralController(CentralController controller) {
		this.controller = controller;
	}
	
	
}
