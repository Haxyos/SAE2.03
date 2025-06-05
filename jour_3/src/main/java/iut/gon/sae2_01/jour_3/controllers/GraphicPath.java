package iut.gon.sae2_01.jour_3.controllers;

import app.model.map.Path;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.control.Label;
import javafx.scene.shape.Line;

/**
 * A graphical representation of a Path using a JavaFX Line.
 * It holds a label positioned at the midpoint of the line,
 * and its visual style (color and stroke width) depends on its state.
 */
public class GraphicPath extends Line {

    private Path path;
    public Label label;

    private SimpleObjectProperty<GraphicPathState> etat = new SimpleObjectProperty<GraphicPathState>();
    private SimpleBooleanProperty isSelected = new SimpleBooleanProperty();
    
    /**
     * Constructs a GraphicPath between two points (startX, startY) and (endX, endY).
     * Initializes the label and binds stroke color and width to the current state.
     * The label is positioned at the midpoint of the line.
     * 
     * @param startX The X coordinate of the start point.
     * @param startY The Y coordinate of the start point.
     * @param endX The X coordinate of the end point.
     * @param endY The Y coordinate of the end point.
     */
    public GraphicPath(double startX, double startY, double endX, double endY) {
        super(startX, startY, endX, endY);
        label = new Label();
        
        this.etat = new SimpleObjectProperty<GraphicPathState>(GraphicPathState.DEFAULT);
        strokeProperty().bind(Bindings.createObjectBinding(() -> etat.get().getColor(), etat));
        strokeWidthProperty().bind(Bindings.createObjectBinding(() -> etat.get().getNb(), etat));
        
        label.layoutXProperty().bind(this.startXProperty().add(this.endXProperty()).divide(2));
        label.layoutYProperty().bind(this.startYProperty().add(this.endYProperty()).divide(2));
    }
    
    /**
     * Returns the label associated with this graphic path.
     * 
     * @return The Label object displayed near the path.
     */
    public Label getText() {
        return this.label;
    }
}
