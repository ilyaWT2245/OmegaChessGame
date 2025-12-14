package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.ChessBoard;

import java.util.List;

public class QueenPiece extends ChessPiece{
    public QueenPiece(int playerID) {
        super(playerID);
    }

    @Override
    boolean canMakeMove(int newRow, int newColumn) {
        return canQueenMakeMove(row, column, newRow, newColumn);
    }

    @Override
    public List<ChessBoard.Cell> getPossibleMoves() {
        return List.of();
    }
}
