package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.KingPiece;

import java.util.ArrayList;
import java.util.List;

public class ChessPlayer {
    private final int ID;
    public List<ChessPiece> takenPieces;
    public List<Integer[]> moves;
    private final KingPiece king;

    private ChessPlayer(KingPiece king) {
        this.ID = king.getPlayerID();
        this.takenPieces = new ArrayList<>();
        this.moves = new ArrayList<>();
        this.king = king;
    }

    public static ChessPlayer createNewPlayer(KingPiece king){
        return new ChessPlayer(king);
    }

    public int getID() {
        return ID;
    }
}
