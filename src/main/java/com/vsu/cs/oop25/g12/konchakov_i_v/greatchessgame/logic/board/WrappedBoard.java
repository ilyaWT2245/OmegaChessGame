package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;

import java.util.Set;

public class WrappedBoard {
    ChessBoard board;

    public WrappedBoard(ChessBoard board) {
        this.board = board;
    }

    public Set<ChessPiece> getPossibleMoves(int row, int col) {
        return this.board.getPossibleMoves(row, col);
    }

    public ChessPiece getPiece(int row, int col) {
        return this.board.getPiece(row, col);
    }

    public Set<Integer> getPlayersThatCanMoveHere(int row, int column) {
        return this.board.getPlayersThatCanMoveHere(row, column);
    }

    public int getWidth() {
        return this.board.getWidth();
    }

    public int getHeight() {
        return this.board.getHeight();
    }

    public int getNumOfPlayers() {
        return this.board.getNumOfPlayers();
    }

    public ChessBoard.Cell[][] getBoard() {
        return this.board.getBoard();
    }
}
