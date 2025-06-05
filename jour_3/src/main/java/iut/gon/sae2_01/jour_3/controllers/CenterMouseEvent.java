package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.input.MouseEvent;

/**
 * Interface defining methods to handle mouse events
 * at the center of an interactive surface (such as a canvas or drawing area).
 */
public interface CenterMouseEvent {

    /**
     * Handles the action to be performed when the mouse is pressed.
     *
     * @param evt The MouseEvent triggered when the mouse is clicked.
     */
    public void mousePressed(MouseEvent evt);

    /**
     * Handles the action to be performed when the mouse is dragged while pressed.
     *
     * @param evt The MouseEvent triggered when the mouse is moved.
     */
    public void mouseDragged(MouseEvent evt);

    /**
     * Handles the action to be performed when the mouse button is released.
     *
     * @param evt The MouseEvent triggered when the mouse is released.
     */
    public void mouseReleased(MouseEvent evt);
}
