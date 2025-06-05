package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.paint.Color;

/**
 * Enum representing different visual states of a GraphicPath,
 * each associated with a specific color and stroke width.
 */
public enum GraphicPathState {
    
    DEFAULT(Color.BLACK),

    HAS_FOCUS(Color.GREEN),
    
    HAS_FOCUS_MODIFIED(Color.DARKGREEN);
    
    private Color color;
    private double nb;
    
    /**
     * Constructor assigning color and default stroke width.
     * 
     * @param color The Color for this state.
     */
    GraphicPathState(Color color){
        this.color = color;
        this.nb = 1;
    }
    
    /**
     * Returns the color associated with the state.
     * 
     * @return Color object for this state.
     */
    public Color getColor() {
        return this.color;
    }
    
    /**
     * Returns the stroke width associated with the state.
     * 
     * @return Stroke width as a Double.
     */
    public Double getNb() {
        return this.nb;
    }
}
