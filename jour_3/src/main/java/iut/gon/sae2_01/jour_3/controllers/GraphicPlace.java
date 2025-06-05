package iut.gon.sae2_01.jour_3.controllers;

import java.util.HashMap;
import java.util.Random;
import java.util.Set;

import app.model.map.Path;
import app.model.map.Place;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class GraphicPlace extends Circle{
	
	
	private CentralController controller;
	private Place place;
	private SimpleObjectProperty<GraphicPlaceState> etat;
	private Label label;
	private double centreX;
	private double centreY;
	
	public GraphicPlace(Place place) {
		super(new Random().nextDouble(0,500), new Random().nextDouble(0,500), 15);
		label = new Label();
		label.setLayoutX(super.getCenterX());
		label.setLayoutY(super.getCenterY());
		this.place = place;
		if (place.isStart()) {
			this.etat = new SimpleObjectProperty<GraphicPlaceState>(GraphicPlaceState.IS_START);
		}
		else if (place.isEnd()) {
			this.etat = new SimpleObjectProperty<GraphicPlaceState>(GraphicPlaceState.IS_END);
		}
		else if (place.isDefeat()) {
			this.etat = new SimpleObjectProperty<GraphicPlaceState>(GraphicPlaceState.IS_DEFEAT);
		}
		else {
			this.etat = new SimpleObjectProperty<GraphicPlaceState>(GraphicPlaceState.IS_DEFAULT);

		}
		this.fillProperty().set(etat.getValue().getColor());
		this.strokeWidthProperty().set(1);
		this.setStroke(Color.BLACK);
		
		this.setOnMousePressed(event -> {
			if (event.getButton() == MouseButton.PRIMARY) {
				centreX = event.getX();
				centreY = event.getY();
				controller.getMainController().placeSelec.set(place);
				this.strokeWidthProperty().bind(Bindings.when(controller.getMainController().placeSelec.isEqualTo(place)).then(5.0).otherwise(1.0));
				event.consume();
			}
		});
		this.setOnMouseDragged(event -> {
			if(event.getButton() == MouseButton.PRIMARY) {
				this.setCenterX(event.getX());
				this.setCenterY(event.getY());
				label.setLayoutX(super.getCenterX());
				label.setLayoutY(super.getCenterY());
			}
		});
		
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
	
	
	public Label getText() {
		return this.label;
	}
}
