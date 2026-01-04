package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;

public class BishopPiece extends ChessPiece{
    public BishopPiece(int playerID) {
        super(playerID);
    }

    @Override
    public boolean markPossibleMoves(MovesCalculator calculator) {
        return calculator.calculateForBishop(this);
    }
}
