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
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

	public final ObservableList<HashMap<Place, SimpleIntegerProperty>> dijkstraData = FXCollections.observableArrayList();
	private List<Place> places;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
	}

	public void postInitialize() {
		// Gestion affichage information de la Place
		ObservableValue<? extends String> obsInt = new SimpleStringProperty(String.valueOf(controller.placeSelec.get().getId()));
		obsInt.addListener((obs, oldVal, newVal) -> {
			id.setText(newVal);
		});
		
		id.setEditable(false);
		
		controller.placeSelec.addListener((obs, oldVal, newVal) -> {
			System.out.print(true);
			namePlace.setText(newVal.getName());
			System.out.print(true);
		});
		
		namePlace.textProperty().addListener((obs, oldVal, newVal) -> {
			System.out.print(true);
			namePlace.setText(newVal);
			System.out.print(true);
		});
		controller.placeSelec.get().nameProperty().addListener((obs, oldVal, newVal) -> {
			System.out.print(true);
			namePlace.setText(newVal);
		});
		namePlace.setEditable(true);
		namePlace.textProperty().addListener((obs, oldVal, newVal) -> {
			controller.placeSelec.get().setName(newVal);
		});
		controller.placeSelec.get().descriptionProperty().addListener((obs, oldVal, newVal) -> {
			descPlace.setText(newVal);
		});
		descPlace.setEditable(true);
		descPlace.textProperty().addListener((obs, oldVal, newVal) -> {
			controller.placeSelec.get().setDescription(newVal);
		});

		// Gestion affichage information Monstre si présent dans la Place
		controller.placeSelec.get().monsterProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal != null) {
				haveMonster.setSelected(true);
			}
			else {
				haveMonster.setSelected(false);
			}
		});
		haveMonster.setMouseTransparent(true);
		haveMonster.setFocusTraversable(false);

		monsterName.setPromptText("Nom du Monstre");
		monsterHP.setPromptText("Nombre maximum d'HP");
		monsterArmor.setPromptText("10");
		monsterAttack.setPromptText("10");
		monsterName.setEditable(false);
		monsterHP.setEditable(false);
		monsterArmor.setEditable(false);
		monsterAttack.setEditable(false);

		haveMonster.selectedProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal != false) {
				Monster monster = controller.placeSelec.get().getMonster();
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
		controller.placeSelec.get().isDefeatProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				defeat.setSelected(true);
			}
			else {
				defeat.setSelected(false);
			}
		});
		controller.placeSelec.get().isEndProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				end.setSelected(true);
			}
			else {
				end.setSelected(false);
			}
		});
		controller.placeSelec.get().isStartProperty().addListener((obs, oldVal, newVal) -> {
			if(newVal == true) {
				start.setSelected(true);
			}
			else {
				start.setSelected(false);
			}
		});

		tableDijkstra.setItems(dijkstraData);

	}

	public void updateTableDijkstra() {
		tableDijkstra.getColumns().clear();
		for (Place place : places) {
			TableColumn<HashMap<Place,SimpleIntegerProperty>, String> column = new TableColumn<>(place.getName());

			column.setCellValueFactory(cellData -> {
				SimpleIntegerProperty distance = cellData.getValue().get(place);
				String value = (distance == null || distance.get() == Integer.MAX_VALUE) ? "∞" : String.valueOf(distance.get());
				return new SimpleStringProperty(value);
			});

			column.setCellFactory(col -> new TableCell<>() {
				@Override
				protected void updateItem(String item, boolean empty) {
					super.updateItem(item, empty);
					if(empty || item == null) {
						setText(null);
						setStyle("");
					}
					else {
						setText(item);
						setTextFill("∞".equals(item) ? javafx.scene.paint.Color.RED : javafx.scene.paint.Color.BLACK);
					}
				}
			});

			tableDijkstra.getColumns().add(column);
		}
	}

	public void setController(MainController controller) {
		this.controller = controller;
	}

	public void launchDijkstra() {
		controller.launchDijkstra();
	}

	@Override
	public void setup(Place place) {
		dijkstraData.clear();
		if(controller.worldActuel != null) {
			this.places = controller.worldActuel.getPlaces();
			updateTableDijkstra();
		}
	}

	@Override
	public void beforeLineFrom(Place place) {
		HashMap<Place, SimpleIntegerProperty> map = new HashMap<Place, SimpleIntegerProperty>();

		if(!dijkstraData.isEmpty()) {
			HashMap<Place, SimpleIntegerProperty> prev = dijkstraData.get(dijkstraData.size() - 1);
			for(Place p : places) {
				int value = prev.getOrDefault(place, new SimpleIntegerProperty(Integer.MAX_VALUE)).get();
				map.put(place, new SimpleIntegerProperty(value));
			}
		}
		else {
			for (Place p : places) {
				map.put(place, new SimpleIntegerProperty(Integer.MAX_VALUE));
			}
		}

		dijkstraData.add(map);
	}

	@Override
	public void beforeNewDistance(Place from, Place to) {
		// TODO Auto-generated method stub

	}

	@Override
	public void newDistance(Place from, Place to, int distance) {
		// TODO Auto-generated method stub

	}

	@Override
	public void afterNewDistance(Place from, Place to) {
		// TODO Auto-generated method stub

	}

	@Override
	public void afterLineFrom(Place current) {
		// TODO Auto-generated method stub

	}

	@Override
	public void tearDown() {
		// TODO Auto-generated method stub

	}

}
