package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class DijkstraController implements Initializable {

	@FXML public TextArea id;
	@FXML public TextField namePlace;
	@FXML public TextField descPlace;
	@FXML public Button beginning;
	@FXML public Button end;
	@FXML public Button defeat;
	@FXML public CheckBox haveMonster;
	@FXML public Button launchDijkstraButton;
	@FXML public TextField playerName;
	@FXML public TextField playerHP;
	@FXML public TextField playerArmor;
	@FXML public TextField playerAttack;
	@FXML public TableView tableDijkstra;
	
	public MainController controller;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		id.textProperty().bind(controller.placeSelect.getId());
		namePlace.textProperty().bind(controller.placeSelect.nameProperty());
		descPlace.textProperty().bind(controller.placeSelect.descriptionProperty());
		
		controller.placeSelect.isStartProperty.addEventHandler();
	}
	
	public void setMainController(MainController controller) {
		this.controller = controller;
	}
	
	public void launchDijkstra() {
		
	}

}
