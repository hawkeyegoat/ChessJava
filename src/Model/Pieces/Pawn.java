package Model.Pieces;
import Model.Color;
public class Pawn extends APiece {
    public Pawn(int theX, int theY, Color theColor) {
        super(theX, theY, theColor);
        name = "pawn";
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
