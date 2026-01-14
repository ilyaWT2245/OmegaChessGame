package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.WrappedBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.KingPiece;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ChessPlayer {
    private final int ID;
    public List<ChessPiece> takenPieces;
    public List<ChessMove> moves;
    private final KingPiece king;

    private MoveStrategy strategy;

    private ChessPlayer(KingPiece king, MoveStrategy strategy) {
        this.ID = king.getPlayerID();
        this.takenPieces = new ArrayList<>();
        this.moves = new ArrayList<>();
        this.king = king;
        this.strategy = strategy; // TODO: iliak|05.01.2026|тут захардкожено, что используется именно стратегия под омега шахматы
    }

    public void setStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
    }

    public static ChessPlayer createNewPlayer(KingPiece king, MoveStrategy strategy){
        return new ChessPlayer(king, strategy);
    }

    public int getID() {
        return ID;
    }

    public KingPiece getKing() {
        return king;
    }

    public ChessMove makeMove(WrappedBoard board) {
        while (true) {
            System.out.println("Игрок " + (this.ID + 1) + ", введите ход: ");
            ChessMove move = strategy.thinkMove(board, this.ID);
            ChessPiece piece = board.getPiece(move.getStartRow(), move.getStartCol());
            move.setPiece(piece);
            if (piece == null) {
                System.out.println("На этой клетке нет фигуры.");
                continue;
            }
//            if (piece.getPlayerID() != this.ID) {
//                System.out.println("Невозможно ходить фигурой противника.");
//                continue;
//            }
            Set<ChessPiece> possibleMoves = board.getPossibleMoves(move.getEndRow(), move.getEndCol());
            if (!possibleMoves.contains(piece)) {
                System.out.println("Невозможный ход!");
                continue;
            }
            return move;
        }
    }
}
