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
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.util.Duration;
import javafx.util.Pair;
import app.ai.world.WorldAnalyzer;

public class MainController implements Initializable{

    public SimpleObjectProperty<Place> placeSelec;
    public World worldActuel;
    public boolean generationEnCours;
    public boolean djikstraEnCours;
    public ObservableList<DijkstraEventListener> listEvent;

    @FXML public CentralController centralController;
    @FXML public RightPanelController rightPanelController;
    @FXML public MenuController menuController;
    @FXML public GestionMondeController gestionMondeController;

    /**
     * Initializes the controller after the root element has been completely processed.
     * Sets up initial world, selected place, and binds subcontrollers.
     * 
     * @param location  URL location
     * @param resources ResourceBundle for localization
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        worldActuel = new World("monde");
        placeSelec = new SimpleObjectProperty<Place>();
        placeSelec.set(new Place(0, null, null, null, null, false, false, false));
        centralController.setController(this);
        rightPanelController.setController(this);
        rightPanelController.postInitialize();
        menuController.setMainController(this);
        gestionMondeController.setMainController(this);
    }

    /**
     * Returns the property holding the selected place.
     * 
     * @return selected place property.
     */
    public SimpleObjectProperty<Place> getPlaceSelec() {
        return this.placeSelec;
    }

    /**
     * Returns true if a generation process is ongoing.
     * 
     * @return true if generation in progress, false otherwise.
     */
    public boolean generationEnCours() {
        return djikstraEnCours;
    }

    /**
     * Returns true if the Dijkstra algorithm is currently running.
     * 
     * @return true if Dijkstra is in progress, false otherwise.
     */
    public boolean djikstraEnCours() {
        return djikstraEnCours;
    }

    /**
     * Launches the Dijkstra algorithm asynchronously and animates
     * the process step by step through registered event listeners.
     * Uses a Timeline with KeyFrames to animate each step with delays.
     */
    public void launchDijkstra() {
        // Check if a place is selected
        if (placeSelec == null) {
            return;
        }

        WorldAnalyzer worldAnalyze = new WorldAnalyzer(worldActuel); 
        CompletableFuture.supplyAsync(() -> worldAnalyze.dijkstraWithSteps(placeSelec.get())).thenAccept(res -> {
            Timeline timeline = new Timeline();
            Duration duration = Duration.millis(250);

            // Iterate over each step of Dijkstra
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
