package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.*;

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
        this.placePiece(new ChampionPiece(0), 10, 1);
        this.placePiece(new ChampionPiece(0), 10, 10);
        this.placePiece(new ChampionPiece(1), 1, 1);
        this.placePiece(new ChampionPiece(1), 1, 10);

        this.placePiece(new RookPiece(0), 10, 2);
        this.placePiece(new RookPiece(0), 10, 9);
        this.placePiece(new RookPiece(1), 1, 2);
        this.placePiece(new RookPiece(1), 1, 9);

        this.placePiece(new KnightPiece(0), 10, 3);
        this.placePiece(new KnightPiece(0), 10, 8);
        this.placePiece(new KnightPiece(1), 1, 3);
        this.placePiece(new KnightPiece(1), 1, 8);

        this.placePiece(new BishopPiece(0), 10, 4);
        this.placePiece(new BishopPiece(0), 10, 7);
        this.placePiece(new BishopPiece(1), 1, 4);
        this.placePiece(new BishopPiece(1), 1, 7);

        this.placePiece(new WizardPiece(0), 11, 0);
        this.placePiece(new WizardPiece(0), 11, 11);
        this.placePiece(new WizardPiece(1), 0, 0);
        this.placePiece(new WizardPiece(1), 0, 11);

        this.placePiece(new QueenPiece(0), 10, 5);
        this.placePiece(new QueenPiece(1), 1, 5);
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
