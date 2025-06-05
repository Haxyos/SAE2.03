package iut.gon.sae2_01.jour_3.controllers;


import app.model.map.Path;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Line;

public class GraphicPath extends Line{
	
	private SimpleDoubleProperty startX = new SimpleDoubleProperty();
	private SimpleDoubleProperty startY = new SimpleDoubleProperty();
	private SimpleDoubleProperty endX = new SimpleDoubleProperty();
	private SimpleDoubleProperty endY = new SimpleDoubleProperty();
	
	private Path path;
	private Label label;
	private SimpleObjectProperty<GraphicPathState> etat = new SimpleObjectProperty<GraphicPathState>();
	private SimpleBooleanProperty isSelected = new SimpleBooleanProperty();
	
	public GraphicPath(GraphicPlace placeDebut, GraphicPlace placeFin) {
		super();
		startX.bind(placeDebut.centerXProperty());
		startY.bind(placeDebut.centerYProperty());
		endX.bind(placeFin.centerXProperty());
		endY.bind(placeFin.centerYProperty());
		label = new Label();
		label.setText("0");
		this.etat = new SimpleObjectProperty<GraphicPathState>(GraphicPathState.DEFAULT);
		strokeProperty().bind(Bindings.createObjectBinding(()-> etat.get().getColor(), etat));
		strokeWidthProperty().bind(Bindings.createObjectBinding(()-> etat.get().getNb(), etat));
		toBack();

	}
	
	public Label getText() {
		return this.label;
	}
	
}
