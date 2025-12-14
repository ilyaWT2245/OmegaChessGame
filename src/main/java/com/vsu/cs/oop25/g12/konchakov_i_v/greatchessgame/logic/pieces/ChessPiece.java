package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.ChessBoard;

import java.util.List;

public abstract class ChessPiece {
    // положение фигуры на поле
    protected int row;
    protected int column;
    private ChessBoard board;
    private final int playerID;

    public ChessPiece(int playerID) {
        this.playerID = playerID;
    }

    /**
     * Может ли фигура сделать ход на новую клетку.
     * @param newRow ряд новой клетки.
     * @param newColumn столбец новой клетки.
     * @return булевское значение
     */
    abstract boolean canMakeMove(int newRow, int newColumn);

    public abstract List<ChessBoard.Cell> getPossibleMoves();

    protected static boolean canRookMakeMove(int row, int col, int newRow, int newCol) {
        return row == newRow || col == newCol;
    }

    protected static boolean canBishopMakeMove(int row, int col, int newRow, int newCol) {
        return row + col == newRow + newCol || row - col == newRow - newCol;
    }

    protected static boolean canQueenMakeMove(int row, int col, int newRow, int newCol) {
        return canBishopMakeMove(row, col, newRow, newCol) || canRookMakeMove(row, col, newRow, newCol);
    }

    protected static boolean canKnightMakeMove(int row, int col, int newRow, int newCol) {
        return (Math.abs(row - newRow) == 2 && Math.abs(col - newCol) == 1) ||
                (Math.abs(row - newRow) == 1 && Math.abs(col - newCol) == 2);
    }

//    protected static List<ChessBoard.Cell> getPossibleRookMoves() {
//        List<ChessBoard.Cell> possibleMoves = new ArrayList<>();
//        ChessBoard.Cell newCell;
//        while
//        return List.of();
//    }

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
}
