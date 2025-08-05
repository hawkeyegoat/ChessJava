package Model;

import Model.Pieces.APiece;
import Model.Pieces.Rook;

public class Board {
    APiece[][] MyStructure;
    public Board() {
        MyStructure = new APiece[8][8];
        MyStructure[0][0] = new Rook(0, 0);

    }

}
