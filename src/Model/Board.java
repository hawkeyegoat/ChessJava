package Model;

import Model.Pieces.*;

import java.util.Arrays;

public class Board {
    public APiece[][] MyStructure;
    public Board() {
        MyStructure = new APiece[8][8];
        MyStructure[0][0] = new Rook(0, 0, Color.BLACK);
        MyStructure[0][1] = new Knight(1, 0, Color.BLACK);
        MyStructure[0][2] = new Bishop(2, 0, Color.BLACK);
        MyStructure[0][3] = new Queen(3,0,Color.BLACK);
        MyStructure[0][4] = new King(4, 0, Color.BLACK);
        MyStructure[0][5] = new Bishop(5, 0, Color.BLACK);
        MyStructure[0][6] = new Knight(7, 0, Color.BLACK);
        MyStructure[0][7] = new Rook(8, 0, Color.BLACK);
        for (int i = 0; i < 8; i++) {
            MyStructure[1][i] = new Pawn(i, 1, Color.BLACK);
        }

        MyStructure[7][0] = new Rook(0, 7, Color.WHITE);
        MyStructure[7][1] = new Knight(1, 7, Color.WHITE);
        MyStructure[7][2] = new Bishop(2, 7, Color.WHITE);
        MyStructure[7][3] = new King(3,7,Color.WHITE);
        MyStructure[7][4] = new Queen(4, 7, Color.WHITE);
        MyStructure[7][5] = new Bishop(5, 7, Color.WHITE);
        MyStructure[7][6] = new Knight(7, 7, Color.WHITE);
        MyStructure[7][7] = new Rook(8, 7, Color.WHITE);

        for (int i = 0; i < 8; i++) {
            MyStructure[6][i] = new Pawn(i, 6, Color.WHITE);
        }
    }

    @Override
    public String toString() {
        String output = Arrays.deepToString(MyStructure).replace("],", "],\n");
        return output;
        /*return "Board{" +
                "MyStructure=" + Arrays.deepToString(MyStructure) +
                '}';*/
    }
}
