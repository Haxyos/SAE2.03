package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;

import java.util.ResourceBundle;

import app.model.entity.Monster;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;

public class DijkstraController implements Initializable {

	@FXML public TextArea id;
	@FXML public TextField namePlace;
	@FXML public TextField descPlace;
	@FXML public ToggleButton start;
	@FXML public ToggleButton end;
	@FXML public ToggleButton defeat;
	@FXML public CheckBox haveMonster;
	@FXML public Button launchDijkstraButton;
	@FXML public TextField monsterName;
	@FXML public TextField monsterHP;
	@FXML public TextField monsterArmor;
	@FXML public TextField monsterAttack;
	@FXML public TableView tableDijkstra;
	
	public MainController controller;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// Gestion affichage information de la Place
		ObservableValue<? extends String> obsInt = new SimpleStringProperty(String.valueOf(controller.placeSelec.getId()));
		id.textProperty().bind(obsInt);
		id.setEditable(false);
		namePlace.textProperty().bind(controller.placeSelec.nameProperty());
		namePlace.setEditable(false);
		descPlace.textProperty().bind(controller.placeSelec.descriptionProperty());
		descPlace.setEditable(false);

		// Gestion affichage information Monstre si présent dans la Place
		controller.placeSelec.monsterProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal != null) {
				haveMonster.setDisable(false);
			}
			else {
				haveMonster.setDisable(true);
			}
		});

		monsterName.setPromptText("Nom du Monstre");
		monsterHP.setPromptText("Nombre maximum d'HP");
		monsterArmor.setPromptText("10");
		monsterAttack.setPromptText("10");

		haveMonster.disabledProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal != false) {
				Monster monster = controller.placeSelec.getMonster();
				monsterName.setText(monster.getName().get());
				monsterHP.setText(String.valueOf(monster.getCurrentHP()));
				monsterArmor.setText(String.valueOf(monster.getArmor()));
				monsterAttack.setText(String.valueOf(monster.getAttack()));
			}
			else {
				monsterName.setText(null);
				monsterHP.setText(null);
				monsterArmor.setText(null);
				monsterAttack.setText(null);
			}
		});


		// Gestion Enabled ou Disabled des ToggleButton en fonction de l'état de la Place
		controller.placeSelec.isDefeatProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				defeat.setDisable(true);
			}
			else {
				defeat.setDisable(false);
			}
		});
		controller.placeSelec.isEndProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				end.setDisable(true);
			}
			else {
				end.setDisable(false);
			}
		});
		controller.placeSelec.isStartProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				start.setDisable(true);
			}
			else {
				start.setDisable(false);
			}
		});
	}

	
	public void setController(MainController controller) {
		this.controller = controller;
	}
	
	public void launchDijkstra() {
		controller.launchDijkstra();
	}

}
