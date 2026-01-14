package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.OmegaChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.*;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.ChampionPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.WizardPiece;

public class OmegaMovesCalculator extends MovesCalculator {
    public OmegaMovesCalculator() {
    }

    public OmegaMovesCalculator(ChessBoard board) {
        super(board);
    }

    public boolean calculateForChampion(ChampionPiece piece) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;

        added = addMoveIfPossible(row - 2, col - 2, board, piece);
        added = addMoveIfPossible(row, col - 2, board, piece);
        added = addMoveIfPossible(row + 2, col - 2, board, piece);
        added = addMoveIfPossible(row + 2, col, board, piece);
        added = addMoveIfPossible(row + 2, col + 2, board, piece);
        added = addMoveIfPossible(row, col + 2, board, piece);
        added = addMoveIfPossible(row - 2, col + 2, board, piece);
        added = addMoveIfPossible(row - 2, col, board, piece);

        added = addMoveIfPossible(row - 1, col - 1, board, piece);
        added = addMoveIfPossible(row - 1, col + 1, board, piece);
        added = addMoveIfPossible(row + 1, col - 1, board, piece);
        added = addMoveIfPossible(row + 1, col + 1, board, piece);

        return added;
    }

    public boolean calculateForWizard(WizardPiece piece) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;

        added = addMoveIfPossible(row - 1, col - 3, board, piece);
        added = addMoveIfPossible(row + 1, col - 3, board, piece);
        added = addMoveIfPossible(row - 1, col + 3, board, piece);
        added = addMoveIfPossible(row + 1, col + 3, board, piece);
        added = addMoveIfPossible(row - 3, col - 1, board, piece);
        added = addMoveIfPossible(row + 3, col - 1, board, piece);
        added = addMoveIfPossible(row - 3, col + 1, board, piece);
        added = addMoveIfPossible(row + 3, col + 1, board, piece);

        added = addMoveIfPossible(row - 1, col - 1, board, piece);
        added = addMoveIfPossible(row - 1, col + 1, board, piece);
        added = addMoveIfPossible(row + 1, col - 1, board, piece);
        added = addMoveIfPossible(row + 1, col + 1, board, piece);

        return added;
    }

    @Override
    public boolean calculateForRook(RookPiece piece) {
        return calculateRookMoves(piece, board);
    }

    @Override
    public boolean calculateForQueen(QueenPiece piece) {
        boolean b1 = calculateRookMoves(piece, board);
        boolean b2 = calculateBishopMoves(piece, board);

        return b1 || b2;
    }

    @Override
    public boolean calculateForKing(KingPiece piece) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;

        added = addMoveIfPossible(row - 1, col - 1, board, piece);
        added = addMoveIfPossible(row, col - 1, board, piece);
        added = addMoveIfPossible(row + 1, col - 1, board, piece);
        added = addMoveIfPossible(row + 1, col, board, piece);
        added = addMoveIfPossible(row + 1, col + 1, board, piece);
        added = addMoveIfPossible(row, col + 1, board, piece);
        added = addMoveIfPossible(row - 1, col + 1, board, piece);
        added = addMoveIfPossible(row - 1, col, board, piece);

        // для рокировки
        // вправо
        boolean canCastle = true;
        if (!piece.hasMoved()) {
            if (board.getPiece(row, col + 1) == null &&
                board.getPiece(row, col + 2) == null &&
                board.getPiece(row, col + 3) != null &&
                !board.getPiece(row, col + 3).hasMoved())
            {
                for (Integer id : board.getPlayersThatCanMoveHere(row, col + 1)) {
                    if (id != piece.getPlayerID()) {
                        canCastle = false;
                        break;
                    }
                }
                for (Integer id : board.getPlayersThatCanMoveHere(row, col + 2)) {
                    if (id != piece.getPlayerID()) {
                        canCastle = false;
                        break;
                    }
                }
            } else {
                canCastle = false;
            }
        } else {
            canCastle = false;
        }
        if (canCastle) {
            added = board.addPossibleMove(piece, row, col + 2);
        }
        // влево
        canCastle = true;
        if (!piece.hasMoved()) {
            if (board.getPiece(row, col - 1) == null &&
                    board.getPiece(row, col - 2) == null &&
                    board.getPiece(row, col - 3) == null &&
                    board.getPiece(row, col - 4) != null &&
                    !board.getPiece(row, col - 4).hasMoved())
            {
                for (Integer id : board.getPlayersThatCanMoveHere(row, col - 1)) {
                    if (id != piece.getPlayerID()) {
                        canCastle = false;
                        break;
                    }
                }
                for (Integer id : board.getPlayersThatCanMoveHere(row, col - 2)) {
                    if (id != piece.getPlayerID()) {
                        canCastle = false;
                        break;
                    }
                }
                for (Integer id : board.getPlayersThatCanMoveHere(row, col - 3)) {
                    if (id != piece.getPlayerID()) {
                        canCastle = false;
                        break;
                    }
                }
            } else {
                canCastle = false;
            }
        } else {
            canCastle = false;
        }
        if (canCastle) {
            added = board.addPossibleMove(piece, row, col + 2);
        }

        return added;
    }

    @Override
    public boolean calculateForBishop(BishopPiece piece) {
        return calculateBishopMoves(piece, board);
    }

    @Override
    public boolean calculateForPawn(PawnPiece piece) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;
        try {
            if (board.getPiece(row + piece.directionY, col) == null) {
                added = board.addPossibleMove(piece, row + piece.directionY, col);
                if (!piece.hasMoved()) {
                    if (board.getPiece(row + (piece.directionY * 2), col) == null) {
                        added = board.addPossibleMove(piece, row + piece.directionY * 2, col);
                        if (board.getPiece(row + (piece.directionY * 3), col) == null) {
                            added = board.addPossibleMove(piece, row + piece.directionY * 3, col);
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException _) {
        }

        try {
            if (
                    (board.getPiece(row + piece.directionY, col + 1) != null) &&
                            board.getPiece(row + piece.directionY, col + 1).getPlayerID() != piece.getPlayerID()
            ) {
                added = board.addPossibleMove(piece, row + piece.directionY, col + 1);
            }
        } catch (IndexOutOfBoundsException _) {

        }
        try {
            if (
                    (board.getPiece(row, col + 1) != null) &&
                            board.getPiece(row, col + 1) == board.getEnPassant()
                            || (board.getPiece(row - piece.directionY, col + 1) != null) &&
                            board.getPiece(row - piece.directionY, col + 1) == board.getEnPassant()
            ) {
                added = board.addPossibleMove(piece, row + piece.directionY, col + 1);
                board.setKillsEnPassant(row + piece.directionY, col + 1);
            }
        } catch (IndexOutOfBoundsException _) {

        }

        try {
            if (
                    (board.getPiece(row + piece.directionY, col - 1) != null) &&
                            board.getPiece(row + piece.directionY, col - 1).getPlayerID() != piece.getPlayerID()
                            || (board.getPiece(row, col - 1) != null) &&
                            board.getPiece(row, col - 1) == board.getEnPassant()
                            || (board.getPiece(row - piece.directionY, col - 1) != null) &&
                            board.getPiece(row - piece.directionY, col - 1) == board.getEnPassant()

            ) {
                added = board.addPossibleMove(piece, row + piece.directionY, col - 1);
            }
        } catch (IndexOutOfBoundsException _) {

        }
        try {
            if (
                    (board.getPiece(row, col - 1) != null) &&
                            board.getPiece(row, col - 1) == board.getEnPassant()
                            || (board.getPiece(row - piece.directionY, col - 1) != null) &&
                            board.getPiece(row - piece.directionY, col - 1) == board.getEnPassant()
            ) {
                added = board.addPossibleMove(piece, row + piece.directionY, col - 1);
                board.setKillsEnPassant(row + piece.directionY, col - 1);
            }
        } catch (IndexOutOfBoundsException _) {

        }

        return added;
    }

    @Override
    public boolean calculateForKnight(KnightPiece piece) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;
        addMoveIfPossible(row + 2, col + 1, board, piece);
        addMoveIfPossible(row - 2, col + 1, board, piece);
        addMoveIfPossible(row + 2, col - 1, board, piece);
        addMoveIfPossible(row - 2, col - 1, board, piece);
        addMoveIfPossible(row + 1, col + 2, board, piece);
        addMoveIfPossible(row - 1, col + 2, board, piece);
        addMoveIfPossible(row + 1, col - 2, board, piece);
        addMoveIfPossible(row - 1, col - 2, board, piece);

        return added;
    }

    protected static boolean calculateRookMoves(ChessPiece piece, ChessBoard board) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;
        for (int newRow = row - 1; newRow > 0; newRow--) {
            if (board.getPiece(newRow, col) != null && board.getPiece(newRow, col).getPlayerID() == piece.getPlayerID()){
                break;
            }
            added = board.addPossibleMove(piece, newRow, col);
            if (board.getPiece(newRow, col) != null) break;
        }
        for (int newRow = row + 1; newRow < board.getWidth() - 1; newRow++) {
            if (board.getPiece(newRow, col) != null && board.getPiece(newRow, col).getPlayerID() == piece.getPlayerID()){
                break;
            }
            added = board.addPossibleMove(piece, newRow, col);
            if (board.getPiece(newRow, col) != null) break;
        }
        for (int newCol = col - 1; newCol > 0; newCol--) {
            if (board.getPiece(row, newCol) != null && board.getPiece(row, newCol).getPlayerID() == piece.getPlayerID()){
                break;
            }
            added = board.addPossibleMove(piece, row, newCol);
            if (board.getPiece(row, newCol) != null) break;
        }
        for (int newCol = col + 1; newCol < board.getHeight() - 1; newCol++) {
            if (board.getPiece(row, newCol) != null && board.getPiece(row, newCol).getPlayerID() == piece.getPlayerID()) {
                break;
            }
            added = board.addPossibleMove(piece, row, newCol);
            if (board.getPiece(row, newCol) != null) break;
        }
        return added;
    }

    protected static boolean calculateBishopMoves(ChessPiece piece, ChessBoard board) {
        int row = piece.getRow(), col = piece.getColumn();
        boolean added = false;

        int newRow = row, newCol = col;
        while (true) {
            newRow--;
            newCol--;
            if (board.getPiece(newRow, newCol) != null
                    && board.getPiece(newRow, newCol).getPlayerID() == piece.getPlayerID()) {
                break;
            }
            if (!isInTheBoard(newRow, newCol, board)) {
                break;
            }
            added = board.addPossibleMove(piece, newRow, newCol);
            if (board.getPiece(newRow, newCol) != null) break;
        }
        newRow = row;
        newCol = col;
        while (true) {
            newRow--;
            newCol++;
            if (board.getPiece(newRow, newCol) != null
                    && board.getPiece(newRow, newCol).getPlayerID() == piece.getPlayerID()) {
                break;
            }
            if (!isInTheBoard(newRow, newCol, board)) {
                break;
            }
            added = board.addPossibleMove(piece, newRow, newCol);
            if (board.getPiece(newRow, newCol) != null) break;
        }
        newRow = row;
        newCol = col;
        while (true) {
            newRow++;
            newCol--;
            if (board.getPiece(newRow, newCol) != null
                    && board.getPiece(newRow, newCol).getPlayerID() == piece.getPlayerID()) {
                break;
            }
            if (!isInTheBoard(newRow, newCol, board)) {
                break;
            }
            added = board.addPossibleMove(piece, newRow, newCol);
            if (board.getPiece(newRow, newCol) != null) break;
        }
        newRow = row;
        newCol = col;
        while (true) {
            newRow++;
            newCol++;
            if (board.getPiece(newRow, newCol) != null
                    && board.getPiece(newRow, newCol).getPlayerID() == piece.getPlayerID()) {
                break;
            }
            if (!isInTheBoard(newRow, newCol, board)) {
                break;
            }
            added = board.addPossibleMove(piece, newRow, newCol);
            if (board.getPiece(newRow, newCol) != null) break;
        }

        return added;
    }

    private static boolean isInTheCorner(int row, int col, ChessBoard board) {
        return (row == 0 && col == 0) ||
                (row == 0 && col == board.getWidth() - 1) ||
                (row == board.getHeight() - 1 && col == 0) ||
                (row == board.getHeight() - 1 && col == board.getWidth() - 1);
    }

    private static boolean isInTheMiddle(int row, int col, ChessBoard board) {
        return (row > 0 && row < board.getHeight() - 1) &&
                (col > 0 && col < board.getWidth() - 1);
    }

    private static boolean isInTheBoard(int row, int col, ChessBoard board) {
        return isInTheCorner(row, col, board) || isInTheMiddle(row, col, board);
    }

    private static boolean addMoveIfPossible(int newRow, int newCol, ChessBoard board, ChessPiece piece) {
        if (isInTheBoard(newRow, newCol, board)) {
            if (board.getPiece(newRow, newCol) == null
                    || board.getPiece(newRow, newCol).getPlayerID() != piece.getPlayerID()) {
                return board.addPossibleMove(piece, newRow, newCol);
            }
        }
        return false;
    }
}
