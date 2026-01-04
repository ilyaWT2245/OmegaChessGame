package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;

public class PawnPiece extends ChessPiece{
    public final int directionY;

    public PawnPiece(int playerID) {
        super(playerID);
        if (playerID % 2 == 0) {
            directionY = -1;
        } else {
            directionY = 1;
        }
    }

    @Override
    public boolean markPossibleMoves(MovesCalculator calculator) {
        return calculator.calculateForPawn(this);
    }
}
