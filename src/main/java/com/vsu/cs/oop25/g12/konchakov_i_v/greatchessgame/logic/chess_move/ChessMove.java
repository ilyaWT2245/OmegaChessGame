package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;

public class ChessMove {
    private final int startRow;
    private final int startCol;
    private final int endRow;
    private final int endCol;

    private ChessPiece piece;
    private boolean isCheck;
    private boolean isMate;
    private boolean isPat;

    public ChessMove(Integer[] move) {
        this.startRow = move[0];
        this.startCol = move[1];
        this.endRow = move[2];
        this.endCol = move[3];
    }

    public ChessMove(Integer[] move, ChessPiece piece) {
        this.startRow = move[0];
        this.startCol = move[1];
        this.endRow = move[2];
        this.endCol = move[3];
        this.piece = piece;
    }

    public void setPiece(ChessPiece piece) {
        this.piece = piece;
    }

    public int getStartCol() {
        return startCol;
    }

    public int getStartRow() {
        return startRow;
    }

    public int getEndCol() {
        return endCol;
    }

    public int getEndRow() {
        return endRow;
    }

    public ChessPiece getPiece() {
        return piece;
    }

    public void setCheck() {
        isCheck = true;
    }

    public void setMate() {
        isMate = true;
    }

    public void setPat() {
        isPat = true;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public boolean isMate() {
        return isMate;
    }

    public boolean isPat() {
        return isPat;
    }
}
