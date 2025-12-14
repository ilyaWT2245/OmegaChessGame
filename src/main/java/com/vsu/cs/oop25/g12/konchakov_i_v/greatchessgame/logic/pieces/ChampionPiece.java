package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.ChessBoard;

import java.util.List;

public class ChampionPiece extends ChessPiece{
    public ChampionPiece(int playerID) {
        super(playerID);
    }

    @Override
    boolean canMakeMove(int newRow, int newColumn) {
        return false;
    }

    @Override
    public List<ChessBoard.Cell> getPossibleMoves() {
        return List.of();
    }
}
