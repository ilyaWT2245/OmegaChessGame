package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.KingPiece;

import java.util.*;

public abstract class ChessBoard {
    private final int WIDTH;
    private final int HEIGHT;
    protected final Cell[][] board;
    private final int numOfPlayers;

    public class Cell {
        private ChessPiece piece;
        private final Set<ChessPiece> possiblePiecesThatCanMoveHere;
        public Cell(ChessPiece piece) {
            this.piece = piece;
            this.possiblePiecesThatCanMoveHere = new HashSet<>();
        }

        void clearPossibleMoves() {
            possiblePiecesThatCanMoveHere.clear();
        }

        void addPossibleMove(ChessPiece piece) {
            possiblePiecesThatCanMoveHere.add(piece);
        }

        Set<ChessPiece> getPossiblePiecesThatCanMoveHere() {
            return possiblePiecesThatCanMoveHere;
        }
    }

    public ChessBoard(int WIDTH, int HEIGHT, int numOfPlayers) {
        this.WIDTH = WIDTH;
        this.HEIGHT = HEIGHT;
        this.board = new Cell[WIDTH][HEIGHT];
        this.numOfPlayers = numOfPlayers;
        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                this.board[i][j] = new Cell(null);
            }
        }
    }

    abstract void placePiecesForGame();

    abstract Set<KingPiece> placeKings();

    public void movePiece(int row, int column, int newRow, int newColumn) {
        ChessPiece piece = getPiece(row, column);
        removePiece(row, column);
        placePiece(piece, newRow, newColumn);
    }

    public ChessPiece getPiece(int row, int column) {
        return board[row][column].piece;
    }

    public void removePiece(int row, int column) {
        board[row][column] = null;
    }

    public void placePiece(ChessPiece piece, int row, int column) {
        board[row][column].piece = piece;
        piece.setBoard(this);
        piece.setRow(row).setCol(column);
    }

    public void markMovesForPiece(int row, int column) {
        ChessPiece piece = getPiece(row, column);
        if (piece == null) return;

        for (Cell move : piece.getPossibleMoves()) {
            move.addPossibleMove(piece);
        }
    }

    public void clearPossibleMovesInCell(int row, int column) {
        board[row][column].clearPossibleMoves();
    }

    public int getWidth() {
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }

    public int getNumOfPlayers() {
        return numOfPlayers;
    }

    public Cell[][] getBoard() {
        return board;
    }
}
