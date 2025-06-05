package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.paint.Color;

public enum GraphicPlaceState {

    IS_DEFAULT(Color.GRAY),
    IS_END(Color.GREEN),
    IS_START(Color.BLUE),
    IS_DEFEAT(Color.BLACK),
    DIJKSTRA_OVER(Color.DARKGRAY),
    DIJKSTRA_VISITED(Color.LIGHTGRAY),
    DIJKSTRA_UNVISITED(Color.RED),
    DIJKSTRA_CURRENT(Color.CYAN),
    DIJKSTRA_MODIFIED(Color.GREEN);

    private Color color;
    private Double nb;

    /**
     * Returns the color associated with the state.
     * 
     * @return Color of the state.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns the numeric value associated with the state.
     * 
     * @return Numeric value of the state.
     */
    public Double getNb() {
        return nb;
    }

    /**
     * Constructor initializing the state with its color and a default numeric value of 1.
     * 
     * @param color The color representing this state.
     */
    GraphicPlaceState(Color color){
        this.color = color;
        this.nb = (double) 1;
    }
}
