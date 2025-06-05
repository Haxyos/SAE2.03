package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import app.ai.fight.Node;
import javafx.beans.property.DoubleProperty;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class CentralController implements Initializable{

	@FXML
	public Pane centre;
	
	private MainController controller;
	private GraphicPlace place;
	private DoubleProperty centreX;
	private DoubleProperty centreY;
	private double prevX;
	private double prevY;
	

	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
				
	}
	
	
	
	public void MousePressed(MouseEvent event) {
		if (event.getButton() == MouseButton.PRIMARY) {
			prevX = event.getX();
			prevY = event.getY();
			for(javafx.scene.Node n : centre.getChildren()) {
				GraphicPlace gp = (GraphicPlace) n;
				gp.strokeWidthProperty().set(1);
			}
			place = (GraphicPlace) event.getTarget();
			controller.placeSelec = place.getPlace();
			centreX = place.centerXProperty();
			centreY = place.centerYProperty();
			place.strokeWidthProperty().set(5);
			event.consume();
		}
	}
	
	public void MouseDragged(MouseEvent event) {
		if(event.getButton() == MouseButton.PRIMARY) {
			place.setCenterX(event.getX());
			place.setCenterY(event.getY());
			
		}
	}
	
	public MainController getMainController() {
		return this.controller;
	}
	
	public void setController(MainController controller) {
		this.controller = controller;
	}
}
