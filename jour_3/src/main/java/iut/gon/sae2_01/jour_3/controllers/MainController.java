package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;

import app.model.map.Place;
import app.model.map.World;
import app.view.event.DijkstraEventListener;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.util.Duration;
import javafx.util.Pair;
import app.ai.world.WorldAnalyzer;

public class MainController implements Initializable{

	public Place placeSelec;
	public World worldActuel;
	public boolean generationEnCours;
	public boolean djikstraEnCours;
	public ObservableList<DijkstraEventListener> listEvent;

	@FXML
	public CentralController centralController;
	@FXML
	public RightPanelController rightPanelController;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		placeSelec = new Place(1, "Place 1", null, null, null, false, true, false);
		centralController.setController(this);
		rightPanelController.setController(this);
		rightPanelController.postInitialize();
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
		// Vérification si une Place est sélectionné
		if (placeSelec == null) {
			return;
		}
		
		WorldAnalyzer worldAnalyze = new WorldAnalyzer(worldActuel); 
		CompletableFuture.supplyAsync(() -> worldAnalyze.dijkstraWithSteps(placeSelec)).thenAccept(res -> {
			Timeline timeline = new Timeline();
			Duration duration = Duration.millis(250);

			// Parcours étape Dijkstra
			for (Pair<Place, HashMap<Place, Integer>> step : res) {
				Place from = step.getKey();
				HashMap<Place, Integer> voisins = step.getValue();
				
				timeline.getKeyFrames().add(new KeyFrame(duration.add(new Duration(250)), evt -> {
                	for(DijkstraEventListener listener : this.listEvent) {
                		listener.beforeLineFrom(from);
                	}
                }));
				
				for (Map.Entry<Place, Integer> entree : voisins.entrySet()) {					
					Place to = entree.getKey();
                    Integer distance = entree.getValue();

                    timeline.getKeyFrames().add(new KeyFrame(duration.add(new Duration(250)), evt -> {
                    	for(DijkstraEventListener listener : this.listEvent) {
                    		listener.beforeNewDistance(from, to);
                    	}
                    }));

                    timeline.getKeyFrames().add(new KeyFrame(duration.add(new Duration(250)), evt -> {
                    	for(DijkstraEventListener listener : this.listEvent) {
                    		listener.newDistance(from, to, distance);
                    	}
                    }));

                    timeline.getKeyFrames().add(new KeyFrame(duration.add(new Duration(250)), evt -> {
                    	for(DijkstraEventListener listener : this.listEvent) {
                    		listener.afterNewDistance(from, to);
                    	}
                    }));
				}
			}
			
			timeline.getKeyFrames().add(new KeyFrame(duration.add(new Duration(250)), evt -> {
            	for(DijkstraEventListener listener : this.listEvent) {
            		listener.tearDown();
            	}
            }));
			
			timeline.play();
		});

	}

}
