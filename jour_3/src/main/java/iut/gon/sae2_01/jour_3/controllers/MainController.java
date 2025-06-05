package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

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
import iut.gon.sae2_01.jour_3.controllers.CentralController;

public class MainController implements Initializable{

	public Place placeSelec;
	public World worldActuel;
	public boolean generationEnCours;
	public boolean djikstraEnCours;
	public ObservableList<DijkstraEventListener> listEvent;

	@FXML
	public CentralController centralController;
	@FXML
	public DijkstraController dijkstraController;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		centralController.setController(this);
		dijkstraController.setController(this);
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
		CompletableFuture
		.supplyAsync(() -> worldAnalyze.dijkstraWithSteps(placeSelec))
		.thenAccept(resultSteps -> {
			Timeline timeline = new Timeline();
			Duration intervalle = Duration.millis(250);
			Duration currentTime = Duration.ZERO;

			// Parcours étape Dijkstra
			for (Pair<Place, HashMap<Place, Integer>> step : resultSteps) {
				Place from = step.getKey();
				HashMap<Place, Integer> voisins = step.getValue();
				
				timeline.getKeyFrames().add(new KeyFrame(currentTime, e -> ((DijkstraEventListener) listEvent).beforeLineFrom(from)));
				
				for (Map.Entry<Place, Integer> entree : voisins.entrySet()) {					
					Place to = entree.getKey();
                    Integer distance = entree.getValue();

                    timeline.getKeyFrames().add(new KeyFrame(currentTime, e -> ((DijkstraEventListener) listEvent).beforeNewDistance(from, to)));
                    currentTime = currentTime.add(intervalle);

                    timeline.getKeyFrames().add(new KeyFrame(currentTime, e -> ((DijkstraEventListener) listEvent).newDistance(from, to, distance)));
                    currentTime = currentTime.add(intervalle);

                    timeline.getKeyFrames().add(new KeyFrame(currentTime, e -> ((DijkstraEventListener) listEvent).afterNewDistance(from, to)));
                    currentTime = currentTime.add(intervalle);
				}
			}
			
			timeline.getKeyFrames().add(new KeyFrame(currentTime, e -> ((DijkstraEventListener) listEvent).tearDown()));
			
			timeline.play();
		});

	}

}
