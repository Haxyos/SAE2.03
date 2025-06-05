package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;

import app.ai.world.WorldGenerator;
import app.model.map.Place;
import app.model.map.World;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.css.PseudoClass;
import javafx.css.Style;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class GestionMondeController implements Initializable{
	private MainController controller;
	@FXML public Label labelVictoire;
	@FXML public Label labelDefaite;
	@FXML public Label labelAutre;
	@FXML public Label labelDebut;
	@FXML public Label labelCouverture;
	@FXML public Label labelMonstre;
	@FXML public Slider sliderDebut;
	@FXML public Slider sliderVictoire;
	@FXML public Slider sliderDefaite;
	@FXML public Slider sliderCouverture;
	@FXML public Slider sliderAutre;
	@FXML public Slider sliderMonstre;
	@FXML public TextField nomMonde;
	@FXML public TextField nbPlaces;
	@FXML public Button buttonGenerate;
	@FXML public CheckBox checkBoxIA;
	@FXML public ProgressBar progressBar;
	public SimpleIntegerProperty valeur = new SimpleIntegerProperty(0);
	
	
	
	public void setMainController(MainController c) {
		controller = c;
		sliderAutre.setDisable(true);
		progressBar.setDisable(true);
		nbPlaces.textProperty().addListener((observable, ov, nv) -> {
			boolean estNombre;
			try {
				Integer.parseInt(nv);
				estNombre = true;
			} catch (NumberFormatException e){
				estNombre = false;
			}
			if (!estNombre) {
				nbPlaces.setText(ov);
			}
		});
		
		
		valeur.bind(Bindings.subtract(100, Bindings.add(sliderDebut.valueProperty(), Bindings.add(sliderVictoire.valueProperty(), sliderDefaite.valueProperty()))));
		labelDefaite.textProperty().bind(Bindings.concat(sliderDefaite.valueProperty().asString(), "% ", "(", nbDefaite(), ")"));
		labelVictoire.textProperty().bind(Bindings.concat(sliderVictoire.valueProperty().asString(), "%", "(", nbVictoire(), ")"));
		labelDebut.textProperty().bind(Bindings.concat(sliderDebut.valueProperty().asString(), "% ", "(", nbDebut(), ")"));
		labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
		labelCouverture.textProperty().bind(Bindings.concat(sliderCouverture.valueProperty().asString(), "% ", "(", nbCouverture(), ")"));
		labelMonstre.textProperty().bind(Bindings.concat(sliderMonstre.valueProperty().asString(), "% ", "(", nbMonstre(), ")"));
		
		
		sliderVictoire.valueProperty().addListener((observable, ov, nv) -> {
			labelVictoire.textProperty().bind(Bindings.concat(sliderVictoire.valueProperty().asString(), "%", "(", nbVictoire(), ")"));
			labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
			
		});
		
		sliderDebut.valueProperty().addListener((observable, ov, nv) -> {
			labelDebut.textProperty().bind(Bindings.concat(sliderDebut.valueProperty().asString(), "% ", "(", nbDebut(), ")"));
			labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
		});
		
		sliderDefaite.valueProperty().addListener((observable, ov, nv)->{
			labelDefaite.textProperty().bind(Bindings.concat(sliderDefaite.valueProperty().asString(), "% ", "(", nbDefaite(), ")"));
			labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
		});
		
		sliderCouverture.valueProperty().addListener((observable, ov, nv) -> {
			labelCouverture.textProperty().bind(Bindings.concat(sliderCouverture.valueProperty().asString(), "% ", "(", nbCouverture(), ")"));
		});
		
		sliderMonstre.valueProperty().addListener((observable, ov, nv) -> {
			labelMonstre.textProperty().bind(Bindings.concat(sliderMonstre.valueProperty().asString(), "% ", "(", nbMonstre(), ")"));
		});
		
		nbPlaces.textProperty().addListener((observable, ov, nv) -> {
			labelMonstre.textProperty().bind(Bindings.concat(sliderMonstre.valueProperty().asString(), "% ", "(", nbMonstre(), ")"));
			labelCouverture.textProperty().bind(Bindings.concat(sliderCouverture.valueProperty().asString(), "% ", "(", nbCouverture(), ")"));
			labelDefaite.textProperty().bind(Bindings.concat(sliderDefaite.valueProperty().asString(), "% ", "(", nbDefaite(), ")"));
			labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
			labelDebut.textProperty().bind(Bindings.concat(sliderDebut.valueProperty().asString(), "% ", "(", nbDebut(), ")"));
			labelVictoire.textProperty().bind(Bindings.concat(sliderVictoire.valueProperty().asString(), "%", "(", nbVictoire(), ")"));
		});
		
		
		
		valeur.addListener((obervable, ov, nv) -> {
			sliderAutre.setValue(Math.max(valeur.doubleValue(), 0));
			if ((nbDefaite() + nbVictoire() + nbDebut()) > Integer.parseInt(nbPlaces.getText())) {
				labelDebut.setTextFill(Color.RED);
				labelVictoire.setTextFill(Color.RED);
				labelDefaite.setTextFill(Color.RED);
				sliderDebut.setStyle("-fx-control-inner-background: red");
				sliderVictoire.setStyle("-fx-control-inner-background: red");
				sliderDefaite.setStyle("-fx-control-inner-background: red");
			}
			else {
				labelDebut.setTextFill(Color.BLACK);
				labelVictoire.setTextFill(Color.BLACK);
				labelDefaite.setTextFill(Color.BLACK);
				sliderDebut.setStyle("-fx-control-inner-background: white");
				sliderVictoire.setStyle("-fx-control-inner-background: white");
				sliderDefaite.setStyle("-fx-control-inner-background: white");
			}
		});
				
	}

	public int calculChemin() {
		int val = 0;
		for (int i = 0 ; i<=Integer.parseInt(nbPlaces.getText()) ; i++) {
			val += i;
		}
		return val;
	}
	
		
	public long nbDefaite () {
		return Math.round(sliderDefaite.getValue()) * Integer.parseInt(nbPlaces.getText()) /100; 
	}
	
	public long nbDebut () {
		return Math.round(sliderDebut.getValue()) * Integer.parseInt(nbPlaces.getText()) /100; 
	}
	
	public long nbVictoire () {
		return Math.round(sliderVictoire.getValue()) * Integer.parseInt(nbPlaces.getText()) /100; 
	}
	
	public long nbAutre () {
		return Math.max(Integer.parseInt(nbPlaces.getText()) - nbDefaite() - nbVictoire() - nbDebut(), 0);
	}
	
	public long nbCouverture () {
		return Math.round(sliderCouverture.valueProperty().get()) * calculChemin() /100; 
	}
	
	public long nbMonstre () {
		return Math.round(sliderMonstre.getValue()) * Integer.parseInt(nbPlaces.getText()) /100; 
		
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
	
	public void genererMonde () {
		System.out.println(sliderDebut.getValue());
		if (Integer.parseInt(nbPlaces.getText()) > 2 && (sliderDebut.getValue() + sliderVictoire.getValue() + sliderDefaite.getValue()) <= 100) {
			progressBar.setProgress(0);
			progressBar.setDisable(false);
			CompletableFuture<Place> completableFututre = new CompletableFuture<>();
			controller.worldActuel = WorldGenerator.builder()
			.name(nomMonde.getText())
			.nbPlace(Integer.parseInt(nbPlaces.getText()))
			.percentageEndPoint(sliderDebut.getValue()/100)
			.percentageStartPoint(sliderVictoire.getValue()/100)
			.percentageDefeatPoint(sliderDefaite.getValue()/100)
			.withAIGeneration(checkBoxIA.isSelected())
			.build()
			.generate ( (place) -> {
				if (checkBoxIA.isSelected()) {
					progressBar.setProgress(progressBar.getProgress() + 1 / Integer.parseInt(nbPlaces.getText()));
				}
			});
		}
		controller.centralController.postInitialize();
	}
	

}
