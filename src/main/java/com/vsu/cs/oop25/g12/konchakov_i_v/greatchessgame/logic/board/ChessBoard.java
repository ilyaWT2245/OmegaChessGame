package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.KingPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.PawnPiece;

import java.util.*;

public abstract class ChessBoard {
    private final int WIDTH;
    private final int HEIGHT;
    protected final Cell[][] board;
    private final int numOfPlayers;

    private ChessPiece enPassant = null;

    public class Cell {
        private ChessPiece piece;
        private final Set<ChessPiece> possiblePiecesThatCanMoveHere;
        private final Set<Integer> playersWhoCanMoveHere;
        boolean killsEnPassant = false;
        public Cell(ChessPiece piece) {
            this.piece = piece;
            this.possiblePiecesThatCanMoveHere = new HashSet<>();
            this.playersWhoCanMoveHere = new HashSet<>();
        }

        void clearPossibleMoves() {
            possiblePiecesThatCanMoveHere.clear();
            playersWhoCanMoveHere.clear();
        }

        boolean addPossibleMove(ChessPiece piece) {
            playersWhoCanMoveHere.add(piece.getPlayerID());
            return possiblePiecesThatCanMoveHere.add(piece);
        }

        Set<ChessPiece> getPossiblePiecesThatCanMoveHere() {
            return possiblePiecesThatCanMoveHere;
        }

        public Set<Integer> getPlayersWhoCanMoveHere() {
            return playersWhoCanMoveHere;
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

    public abstract void placePiecesForGame();

    public abstract List<KingPiece> placeKings();

    public ChessPiece getPiece(int row, int column) {
        return board[row][column].piece;
    }

    public void removePiece(int row, int column) {
        board[row][column].piece = null;
    }

    public void placePiece(ChessPiece piece, int row, int column) {
        board[row][column].piece = piece;
        piece.setBoard(this);
        piece.setRow(row).setCol(column);
    }

    public void movePiece(ChessPiece piece, int row, int column) {
        board[row][column].piece = piece;
        piece.move(row, column);
    }

    public void clearPossibleMovesInCell(int row, int column) {
        board[row][column].clearPossibleMoves();
        board[row][column].killsEnPassant = false;
    }

    public Set<ChessPiece> getPossibleMoves(int row, int column) {
        return board[row][column].getPossiblePiecesThatCanMoveHere();
    }

    public Set<Integer> getPlayersThatCanMoveHere(int row, int column) {
        return board[row][column].getPlayersWhoCanMoveHere();
    }

    public boolean addPossibleMove(ChessPiece piece, int row, int column) {
        return board[row][column].addPossibleMove(piece);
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

    public void setEnPassant(ChessPiece enPassant) {
        if (enPassant != null && enPassant instanceof PawnPiece) {
            this.enPassant = enPassant;
        } else {
            this.enPassant = null;
        }
    }

    public ChessPiece getEnPassant() {
        return enPassant;
    }

    public boolean doesKillEnPassant(int row, int  col) {
        return board[row][col].killsEnPassant;
    }

    public void setKillsEnPassant(int row, int col) {
        board[row][col].killsEnPassant = true;
    }
}
