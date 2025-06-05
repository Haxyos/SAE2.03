package iut.gon.sae2_01.jour_3;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class GestionMondeController {
	//private Controller controller;
	@FXML public Label labelVictoire;
	@FXML public Label labelDefaite;
	@FXML public Label labelAutre;
	@FXML public Label labelDebut;
	@FXML public Label labelCouverture;
	@FXML public Slider sliderDebut;
	@FXML public Slider sliderVictoire;
	@FXML public Slider sliderDefaite;
	@FXML public Slider sliderCouverture;
	@FXML public Slider sliderAutre;
	@FXML public TextField nomMonde;
	@FXML public TextField nbPlaces;
	
	public void setMainController(Controller c) {
		controller = c;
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
		sliderAutre.setDisable(true);
		sliderAutre.valueProperty().bind(Bindings.subtract(100, Bindings.add(sliderDebut.valueProperty(), Bindings.add(sliderVictoire.valueProperty(), sliderDefaite.valueProperty()))));
		labelDefaite.textProperty().bind(Bindings.concat(sliderDefaite.valueProperty().asString(), "%", "(", nbDefaite(), ")"));
		labelVictoire.textProperty().bind(Bindings.concat(sliderVictoire.valueProperty().asString(), "%", "(", nbVictoire(), ")"));
		labelDebut.textProperty().bind(Bindings.concat(sliderDebut.valueProperty().asString(), "%", "(", nbDebut(), ")"));
		labelAutre.textProperty().bind(Bindings.concat(sliderAutre.valueProperty().asString(), "%", "(", nbAutre(), ")"));
		labelCouverture.textProperty().bind(Bindings.concat(sliderCouverture.valueProperty().asString(), "%", "(", nbCouverture(), ")"));
		
		//sliderDebut.backgroundProperty().bind(Bindings.when(Bindings.greaterThan(Bindings.add(sliderDebut.valueProperty(), Bindings.add(sliderVictoire.valueProperty(), sliderDefaite.valueProperty())), 100)), sliderDebut.setBackground(null));
		
	}
	
	public int calculChemin() {
		int val = 0;
		for (int i = 0 ; i<Integer.parseInt(nbPlaces.getText()) ; i++) {
			val += i;
		}
		return val;
	}int val = 
	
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

}
