package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.KingPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.PawnPiece;

import java.util.Set;

public class OmegaChessBoard extends ChessBoard{
    public OmegaChessBoard() {
        super(12, 12, 2);
    }

    @Override
    void placePiecesForGame() {
        for (int i = 1; i < 11; i++) {
            this.placePiece(new PawnPiece(0), 9, i);
            this.placePiece(new PawnPiece(1), 2, i);
        }
    }

    @Override
    Set<KingPiece> placeKings() {
        KingPiece king1 = new KingPiece( 0);
        KingPiece king2 = new KingPiece(1);

        this.placePiece(king1, 10, 6);
        this.placePiece(king2, 1, 6);

        return Set.of(king1, king2);
    }
}
