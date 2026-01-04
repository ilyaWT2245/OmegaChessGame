package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;

public class ChessMove {
    private final int fromRow;
    private final int fromCol;
    private final int toRow;
    private final int toCol;

    private ChessPiece piece;
    private boolean isCheck;
    private boolean isMate;
    private boolean isPat;

    public ChessMove(Integer[] move) {
        this.fromRow = move[0];
        this.fromCol = move[1];
        this.toRow = move[2];
        this.toCol = move[3];
    }

    public ChessMove(Integer[] move, ChessPiece piece) {
        this.fromRow = move[0];
        this.fromCol = move[1];
        this.toRow = move[2];
        this.toCol = move[3];
        this.piece = piece;
    }

    public void setPiece(ChessPiece piece) {
        this.piece = piece;
    }

    public int getFromCol() {
        return fromCol;
    }

    public int getFromRow() {
        return fromRow;
    }

    public int getToCol() {
        return toCol;
    }

    public int getToRow() {
        return toRow;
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
