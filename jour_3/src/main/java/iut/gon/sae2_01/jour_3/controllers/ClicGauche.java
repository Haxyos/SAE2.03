package iut.gon.sae2_01.jour_3.controllers;

import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;

/**
 * Implementation of the CenterMouseEvent interface to handle left-click mouse events.
 * Allows to remember the initial mouse position when pressed.
 * Drag and release actions are to be implemented.
 */
public class ClicGauche implements CenterMouseEvent {

    private double posXSouris;
    private double posYSouris;

    /**
     * Handles the event when the left mouse button is pressed.
     * Records the mouse position at the moment of the click.
     *
     * @param evt The MouseEvent triggered when the mouse button is pressed.
     */
    @Override
    public void mousePressed(MouseEvent evt) {
        posXSouris = evt.getX();
        posYSouris = evt.getY();
    }

    /**
     * Handles the event when the mouse is dragged with the left button pressed.
     * Currently not implemented.
     *
     * @param evt The MouseEvent triggered when the mouse is dragged.
     */
    @Override
    public void mouseDragged(MouseEvent evt) {
        // TODO Auto-generated method stub
    }

    /**
     * Handles the event when the left mouse button is released.
     * Currently not implemented.
     *
     * @param evt The MouseEvent triggered when the mouse button is released.
     */
    @Override
    public void mouseReleased(MouseEvent evt) {
        // TODO Auto-generated method stub
    }
}

