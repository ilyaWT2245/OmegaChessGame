package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;

public abstract class ChessPiece {
    // положение фигуры на поле
    protected int row;
    protected int column;
    protected ChessBoard board;
    private final int playerID;

    private boolean hasMoved;

    public ChessPiece(int playerID) {
        this.playerID = playerID;
        hasMoved = false;
    }

    public abstract boolean markPossibleMoves(MovesCalculator calculator);

    public int getPlayerID() {
        return playerID;
    }

    public void setBoard(ChessBoard board) {
        this.board = board;
    }

    public ChessPiece setRow(int row) {
        if (board != null && (row >= 0 && row < board.getHeight())) {
            this.row = row;
        }
        return this;
    }

    public ChessPiece setCol(int col) {
        if (board != null && (col >= 0 && col < board.getHeight())) {
            this.column = col;
        }
        return this;
    }

    public void move(int row, int col) {
        this.setRow(row).setCol(col);
        this.hasMoved = true;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean hasMoved() {
        return hasMoved;
    }
}
