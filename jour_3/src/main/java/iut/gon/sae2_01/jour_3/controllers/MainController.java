package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import app.model.map.Place;
import app.model.map.World;
import app.view.event.DijkstraEventListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import app.ai.world.WorldAnalyzer;
import iut.gon.sae2_01.jour_3.controllers.CentralController;

public class MainController implements Initializable{

	public Place placeSelec;
	public World worldActuel;
	public boolean generationEnCours;
	public boolean djikstraEnCours;
	public ObservableList<DijkstraEventListener> listEvent;
	
	@FXML
	public CentralController centralController;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		centralController.setController(this);
		
	}
	
	public Place getPlaceSelec() {
		return this.placeSelec;
	}
	
	public boolean generationEnCours() {
		return djikstraEnCours;
		
	}
	
	public boolean djikstraEnCours() {
		return djikstraEnCours;
		
	}
	
	public void launchDijkstra() {
		if (placeSelec != null) {
			
		}
	}
	
}
