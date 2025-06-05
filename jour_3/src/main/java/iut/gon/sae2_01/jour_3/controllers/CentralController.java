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

public class CentralController implements Initializable{

	@FXML
	public Pane centre;
	
	private World world;
	private HashMap<Place, GraphicPlace> mapGraphicPlace;
	private HashMap<Path, GraphicPath> mapGraphicPath;
	private MainController controller;
	private GraphicPlace place;
	private GraphicPath path;
	

	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		this.mapGraphicPlace = new HashMap<Place, GraphicPlace>();
		this.mapGraphicPath = new HashMap<Path, GraphicPath>();
		world = new World("test");
		Place place1 = new Place(0, "place1", world);
		Place place2 = new Place(1, "place1", world);
		Place place3 = new Place(2, "place1", world);
		world.addPlace(place1);
		world.addPlace(place2);
		world.addPlace(place3);
		world.addPath(new Path(10, place1, place2));
		for (int i = 0; i < world.getPlaces().size(); i++) {
			this.place = new GraphicPlace(world.getPlaces().get(i));
			this.mapGraphicPlace.put(world.getPlaces().get(i), this.place);
			centre.getChildren().addAll(place, place.getText());
			
			
		}
		for (Path p : world.getPaths()) {
			this.path = new GraphicPath(mapGraphicPlace.get(p.getFirstPlace()), mapGraphicPlace.get(p.getSecondPlace()));
			mapGraphicPath.put(p, path);
			centre.getChildren().addAll(path, path.getText());
		}
		
	}
	
	
	public MainController getMainController() {
		return this.controller;
	}
	
	
	
	public void setController(MainController controller) {
		this.controller = controller;
	}
}
