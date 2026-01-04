package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.*;

/**
 * ТУТ ПОКА ЗАГЛУШКИ, ТАК КАК ПОКА СДЕЛАНО ТОЛЬКО ДЛЯ ОМЕГА ШАХМАТ
 */
public class MovesCalculator {
    protected ChessBoard board;

    public MovesCalculator() {
        board = null;
    }

    public MovesCalculator(ChessBoard board) {
        this.board = board;
    }

    public void setBoard(ChessBoard board) {
        this.board = board;
    }

    public boolean calculateForRook(RookPiece piece) {
        return true;
    }

    public boolean calculateForQueen(QueenPiece piece) {
        return true;
    }

    public boolean calculateForKing(KingPiece piece) {
        return true;
    }

    public boolean calculateForBishop(BishopPiece piece) {
        return true;
    }

    public boolean calculateForPawn(PawnPiece piece) {
        return true;
    }

    public boolean calculateForKnight(KnightPiece piece) {
        return true;
    }
}
