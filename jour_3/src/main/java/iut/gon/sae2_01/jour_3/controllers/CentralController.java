package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.Pane;

public class CentralController implements Initializable{

	@FXML
	public Pane centre;
	private Controller controller;
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		
	}
	
	public void setController(Controller controller) {
		this.controller = controller;
	}
	
}
