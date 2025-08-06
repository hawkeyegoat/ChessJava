package Model.Pieces;

import Model.Color;

public abstract class APiece {
    String name;
    int myX;
    int myY;
    Color myColor;
    boolean hasMoved;
    boolean isCaptured;
    protected APiece(int theX, int theY, Color theColor) {
        myX = theX;
        myY = theY;
        myColor = theColor;
        hasMoved = false;
        isCaptured = false;
    }

    @Override
    public String toString() {
        return name;
    }
}
