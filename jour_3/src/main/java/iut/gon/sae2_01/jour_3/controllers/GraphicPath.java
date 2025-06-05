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
	
	
	private Path path;
	public Label label;
	private SimpleObjectProperty<GraphicPathState> etat = new SimpleObjectProperty<GraphicPathState>();
	private SimpleBooleanProperty isSelected = new SimpleBooleanProperty();
	
	public GraphicPath(double startX, double startY, double endX, double endY) {
		super(startX, startY, endX, endY);
		label = new Label();
		
		this.etat = new SimpleObjectProperty<GraphicPathState>(GraphicPathState.DEFAULT);
		strokeProperty().bind(Bindings.createObjectBinding(()-> etat.get().getColor(), etat));
		strokeWidthProperty().bind(Bindings.createObjectBinding(()-> etat.get().getNb(), etat));
		
		label.layoutXProperty().bind(this.startXProperty().add(this.endXProperty()).divide(2));
		label.layoutYProperty().bind(this.startYProperty().add(this.endYProperty()).divide(2));
		toBack();
	}
	
	public Label getText() {
		return this.label;
	}
	
}
