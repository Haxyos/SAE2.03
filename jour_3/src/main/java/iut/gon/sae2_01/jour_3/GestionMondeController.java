package iut.gon.sae2_01.jour_3;

import java.util.concurrent.CompletableFuture;

import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class GestionMondeController {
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
		
		
		sliderAutre.valueProperty().bind(Bindings.subtract(100, Bindings.add(sliderDebut.valueProperty(), Bindings.add(sliderVictoire.valueProperty(), sliderDefaite.valueProperty()))));
		labelDefaite.textProperty().bind(Bindings.concat(sliderDefaite.valueProperty().asString(), "% ", "(", nbDefaite(), ")"));
		labelVictoire.textProperty().bind(Bindings.concat(sliderVictoire.valueProperty().asString(), "%", "(", nbVictoire(), ")"));
		labelDebut.textProperty().bind(Bindings.concat(sliderDebut.valueProperty().asString(), "% ", "(", nbDebut(), ")"));
		labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "% ", "(", nbAutre(), ")"));
		labelCouverture.textProperty().bind(Bindings.concat(sliderCouverture.valueProperty().asString(), "% ", "(", nbCouverture(), ")"));
		labelMonstre.textProperty().bind(Bindings.concat(sliderMonstre.valueProperty().asString(), "% ", "(", nbMonstre(), ")"));
		
		labelAutre.textProperty().addListener((obervable, ov, nv) -> {
			if (Integer.parseInt(String.valueOf(nv)) <= 0 ) {
				labelDebut.setTextFill(Color.RED);
				labelVictoire.setTextFill(Color.RED);
				labelDefaite.setTextFill(Color.RED);
			}
			else {
				labelDebut.setTextFill(Color.WHITE);
				labelVictoire.setTextFill(Color.WHITE);
				labelDefaite.setTextFill(Color.WHITE);
			}
		});
		
		//sliderDebut.backgroundProperty().bind(Bindings.when(Bindings.greaterThan(Bindings.add(sliderDebut.valueProperty(), Bindings.add(sliderVictoire.valueProperty(), sliderDefaite.valueProperty())), 100)), sliderDebut.setBackground(null));
		
	}
	
	private void changeCouleur() {
		labelVictoire.setBackground(null);
	}

	public int calculChemin() {
		int val = 0;
		for (int i = 0 ; i<Integer.parseInt(nbPlaces.getText()) ; i++) {
			val += i;
		}
		return val;
	}
	
	public double totalSliders () {
		return sliderDebut.getValue() + sliderVictoire.getValue() + sliderDefaite.getValue();
	}
	
	public long nbDefaite () {
		return Math.round(sliderDefaite.getValue()) * Integer.parseInt(nbPlaces.getText()) ; 
	}
	
	public long nbDebut () {
		return Math.round(sliderDebut.getValue()) * Integer.parseInt(nbPlaces.getText()) ; 
	}
	
	public long nbVictoire () {
		return Math.round(sliderVictoire.getValue()) * Integer.parseInt(nbPlaces.getText()) ; 
	}
	
	public long nbAutre () {
		return Integer.parseInt(nbPlaces.getText()) - nbAutre() - nbVictoire() - nbDebut();
	}
	
	public long nbCouverture () {
		return Math.round(sliderCouverture.getValue()) * Integer.parseInt(nbPlaces.getText()) ; 
	}
	
	public long nbMonstre () {
		
		return Math.round(sliderMonstre.getValue()) * Integer.parseInt(nbPlaces.getText()) ; 
		
	}
	
	public void genererMonde () {
		if (Integer.parseInt(nbPlaces.getText()) >2 && (sliderDebut.getValue() + sliderVictoire.getValue() + sliderDefaite.getValue()) <= 100) {
			progressBar.setProgress(0);
			progressBar.setDisable(false);
			CompletableFuture<Place> completableFututre = new CompletableFuture<>();
			WorldGenerator.builder()
			.name(nomMonde.getText())
			.nbPlace(Integer.parseInt(nbPlaces.getText()))
			.percentageEndPoint(sliderVictoire.getValue())
			.percentageStartPoint(sliderDebut.getValue())
			.percentageDefeatPoint(sliderDefaite.getValue())
			.withAIGeneration(checkBoxIA.isPressed())
			.build()
			.generate ( (place) -> {
				if (checkBoxIA.ispressed()) {
					progressBar.setProgress(progressBar.getProgress() + 1 / Integer.parseInt(nbPlaces.getText()));
				}
			});
		}
	}
	

}
