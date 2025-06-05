package iut.gon.sae2_01.jour_3.controllers;

import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;

import app.model.entity.Monster;
import app.model.map.Place;
import app.view.event.DijkstraEventListener;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;

public class RightPanelController implements Initializable, DijkstraEventListener {

    @FXML public TextField id;
    @FXML public TextField namePlace;
    @FXML public TextArea descPlace;
    @FXML public ToggleButton start;
    @FXML public ToggleButton end;
    @FXML public ToggleButton defeat;
    @FXML public CheckBox haveMonster;
    @FXML public Button launchDijkstraButton;
    @FXML public TextField monsterName;
    @FXML public TextField monsterHP;
    @FXML public TextField monsterArmor;
    @FXML public TextField monsterAttack;

    @FXML public TableView<HashMap<Place, SimpleIntegerProperty>> tableDijkstra;

    public MainController controller;
    public final javafx.collections.ObservableList<HashMap<Place, SimpleIntegerProperty>> dijkstraData = javafx.collections.FXCollections.observableArrayList();
    private List<Place> places;

    /**
     * Initializes the controller; this method is called automatically by JavaFX.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialization logic is deferred to postInitialize
    }

    /**
     * Called after the controller is linked to the scene graph to setup UI components and bindings.
     */
    public void postInitialize() {
        // Configure fields for editing and interaction
        id.setEditable(false);
        namePlace.setEditable(true);
        descPlace.setEditable(true);

        // Make toggle buttons non-interactive (display only)
        start.setMouseTransparent(true);
        end.setMouseTransparent(true);
        defeat.setMouseTransparent(true);

        // Listen for changes to the selected place, update fields accordingly
        controller.placeSelec.addListener((obs, oldVal, newVal) -> {
            id.setText(String.valueOf(newVal.getId()));
            namePlace.setText(newVal.getName());
            descPlace.setText(newVal.getDescription());
            start.setSelected(newVal.isStart());
            end.setSelected(newVal.isEnd());
            defeat.setSelected(newVal.isDefeat());
            changeValueMonster(newVal);
        });

        // Update model when text fields change
        namePlace.textProperty().addListener((obs, oldVal, newVal) -> {
            controller.placeSelec.get().setName(newVal);
        });
        descPlace.textProperty().addListener((obs, oldVal, newVal) -> {
            controller.placeSelec.get().setDescription(newVal);
        });

        // Setup monster-related fields: set prompts and make read-only
        monsterName.setPromptText("Nom du Monstre");
        monsterHP.setPromptText("Nombre maximum d'HP");
        monsterArmor.setPromptText("10");
        monsterAttack.setPromptText("10");

        monsterName.setEditable(false);
        monsterName.setDisable(false);
        monsterName.setMouseTransparent(true);

        monsterHP.setEditable(false);
        monsterHP.setDisable(false);
        monsterHP.setMouseTransparent(true);

        monsterArmor.setEditable(false);
        monsterArmor.setDisable(false);
        monsterArmor.setMouseTransparent(true);

        monsterAttack.setEditable(false);
        monsterAttack.setDisable(false);
        monsterAttack.setMouseTransparent(true);

        // Handle the haveMonster checkbox to add or remove monster from the place
        haveMonster.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                if (controller.placeSelec != null) {
                    controller.placeSelec.get().setMonster(new Monster());
                    changeValueMonster(controller.placeSelec.get());
                }
            } else {
                if (controller.placeSelec != null) {
                    controller.placeSelec.get().setMonster(null);
                    changeValueMonster(controller.placeSelec.get());
                }
            }
        });

        // Set table's data source for Dijkstra results
        tableDijkstra.setItems(dijkstraData);
    }

    /**
     * Updates monster-related text fields with the monster data of the given place.
     * If no monster is present, clears the fields and unchecks the checkbox.
     * 
     * @param newVal the place to display monster info for
     */
    public void changeValueMonster(Place newVal) {
        if (newVal.getMonster() != null) {
            haveMonster.setSelected(true);
            monsterName.setText(newVal.getMonster().getName().get());
            monsterHP.setText(String.valueOf(newVal.getMonster().getCurrentHP()));
            monsterArmor.setText(String.valueOf(newVal.getMonster().getArmor()));
            monsterAttack.setText(String.valueOf(newVal.getMonster().getAttack()));
        } else {
            haveMonster.setSelected(false);
            monsterName.setText(null);
            monsterHP.setText(null);
            monsterArmor.setText(null);
            monsterAttack.setText(null);
        }
    }

    /**
     * Updates the columns of the Dijkstra table based on the current list of places.
     * Each column corresponds to a place and shows distances.
     */
    public void updateTableDijkstra() {
        tableDijkstra.getColumns().clear();

        for (Place place : places) {
            TableColumn<HashMap<Place, SimpleIntegerProperty>, String> column = new TableColumn<>(place.getName());

            // Define how to retrieve the cell value for each place from the map
            column.setCellValueFactory(cellData -> {
                SimpleIntegerProperty distance = cellData.getValue().get(place);
                String value = (distance == null || distance.get() == Integer.MAX_VALUE) ? "∞" : String.valueOf(distance.get());
                return new SimpleStringProperty(value);
            });

            // Customize cell rendering: show infinity in red, others in black
            column.setCellFactory(col -> new TableCell<>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setStyle("");
                    } else {
                        setText(item);
                        setTextFill("∞".equals(item) ? javafx.scene.paint.Color.RED : javafx.scene.paint.Color.BLACK);
                    }
                }
            });

            tableDijkstra.getColumns().add(column);
        }
    }

    /**
     * Sets the reference to the main controller.
     * 
     * @param controller the main controller instance
     */
    public void setController(MainController controller) {
        this.controller = controller;
    }

    /**
     * Invokes the Dijkstra algorithm via the main controller.
     */
    public void launchDijkstra() {
        controller.launchDijkstra();
    }

    /**
     * Initializes the Dijkstra display with the current places.
     * Clears previous data and rebuilds the table columns.
     * 
     * @param place ignored parameter from the interface, not used here
     */
    @Override
    public void setup(Place place) {
        dijkstraData.clear();
        if (controller.worldActuel != null) {
            this.places = controller.worldActuel.getPlaces();
            updateTableDijkstra();
        }
    }

    /**
     * Prepares a new row in the Dijkstra table for the distances from a given place.
     * Copies previous distances if available, or sets all to infinity.
     * 
     * @param place the place from which distances are computed
     */
    @Override
    public void beforeLineFrom(Place place) {
        HashMap<Place, SimpleIntegerProperty> map = new HashMap<>();

        if (!dijkstraData.isEmpty()) {
            HashMap<Place, SimpleIntegerProperty> prev = dijkstraData.get(dijkstraData.size() - 1);
            for (Place p : places) {
                int value = prev.getOrDefault(place, new SimpleIntegerProperty(Integer.MAX_VALUE)).get();
                map.put(place, new SimpleIntegerProperty(value));
            }
        } else {
            for (Place p : places) {
                map.put(place, new SimpleIntegerProperty(Integer.MAX_VALUE));
            }
        }

        dijkstraData.add(map);
    }

    @Override
    public void beforeNewDistance(Place from, Place to) {
        // No implementation needed yet
    }

    @Override
    public void newDistance(Place from, Place to, int distance) {
        // No implementation needed yet
    }

    @Override
    public void afterNewDistance(Place from, Place to) {
        // No implementation needed yet
    }

    @Override
    public void afterLineFrom(Place current) {
        // No implementation needed yet
    }

    @Override
    public void tearDown() {
        // No implementation needed yet
    }

}
