package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.HashMap;
import java.util.ResourceBundle;

import app.ai.fight.Node;
import app.ai.world.WorldGenerator;
import app.ai.world.WorldGenerator.Builder;
import app.model.map.Path;
import app.model.map.Place;
import app.model.map.World;
import javafx.beans.property.DoubleProperty;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

/**
 * Contrôleur central chargé de l'affichage graphique des lieux (Place)
 * et des chemins (Path) dans une interface graphique JavaFX.
 * Ce contrôleur interagit avec un contrôleur principal (MainController)
 * pour représenter un monde sous forme graphique.
 */
public class CentralController implements Initializable {

    @FXML
    public Pane centre;

    private HashMap<Place, GraphicPlace> mapGraphicPlace;
    private HashMap<Path, GraphicPath> mapGraphicPath;
    private MainController controller;
    private GraphicPlace place;
    private GraphicPath path;

    /**
     * Initializes the graphical components in the center pane after initial loading.
     * Maps the model objects (Place and Path) to their graphical representations
     * (GraphicPlace and GraphicPath) and adds them to the central container.
     */
    public void postInitialize() {
        centre.getChildren().clear();
        this.mapGraphicPlace = new HashMap<Place, GraphicPlace>();
        this.mapGraphicPath = new HashMap<Path, GraphicPath>();
        for (int i = 0; i < controller.worldActuel.getPlaces().size(); i++) {
            this.place = new GraphicPlace(controller.worldActuel.getPlaces().get(i));
            this.place.setCentralController(this);
            this.mapGraphicPlace.put(controller.worldActuel.getPlaces().get(i), this.place);
            centre.getChildren().addAll(place, place.getText());
        }
        for (Path p : controller.worldActuel.getPaths()) {
            this.path = new GraphicPath(
                mapGraphicPlace.get(p.getFirstPlace()).getCenterX(),
                mapGraphicPlace.get(p.getFirstPlace()).getCenterY(),
                mapGraphicPlace.get(p.getSecondPlace()).getCenterX(),
                mapGraphicPlace.get(p.getSecondPlace()).getCenterY()
            );
            path.startXProperty().bind((mapGraphicPlace.get(p.getFirstPlace()).centerXProperty()));
            path.startYProperty().bind((mapGraphicPlace.get(p.getFirstPlace()).centerYProperty()));
            path.endXProperty().bind((mapGraphicPlace.get(p.getSecondPlace()).centerXProperty()));
            path.endYProperty().bind((mapGraphicPlace.get(p.getSecondPlace()).centerYProperty()));
            path.label.setText(p.getLength() + "");
            mapGraphicPath.put(p, path);
            centre.getChildren().addAll(path, path.getText());
            path.toBack();
        }
    }

    /**
     * Gets the mapping between Place objects and their graphical representations.
     *
     * @return A HashMap associating each Place with its corresponding GraphicPlace.
     */
    public HashMap<Place, GraphicPlace> getMapGraphicPlace() {
        return mapGraphicPlace;
    }

    /**
     * Gets the mapping between Path objects and their graphical representations.
     *
     * @return A HashMap associating each Path with its corresponding GraphicPath.
     */
    public HashMap<Path, GraphicPath> getMapGraphicPath() {
        return mapGraphicPath;
    }

    /**
     * Initializes the controller with necessary resources. (Not used here)
     *
     * @param location  The location used to resolve relative resource paths.
     * @param resources The resource bundle used for internationalization.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Standard initialization not used
    }

    /**
     * Gets the main controller of the application.
     *
     * @return The MainController associated with this controller.
     */
    public MainController getMainController() {
        return this.controller;
    }

    /**
     * Sets the main controller of the application.
     *
     * @param controller The MainController to associate with this controller.
     */
    public void setController(MainController controller) {
        this.controller = controller;
    }
}
