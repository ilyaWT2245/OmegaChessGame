package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.WrappedBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;
import jdk.jshell.spi.SPIResolutionException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BotMoveStrategy implements MoveStrategy{
    @Override
    public ChessMove thinkMove(WrappedBoard board, int ID) {
        ChessMove move = null;
        boolean willKill = false;
        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                if (board.getPiece(i, j) == null) {
                    if (!willKill){
                        ArrayList<ChessPiece> movesHere = new ArrayList<>();
//                        Set<ChessPiece> movesHere = board.getPossibleMoves(i, j);
                        for (ChessPiece piece : board.getPossibleMoves(i, j)) {
                            if (piece.getPlayerID() == ID) {
                                movesHere.add(piece);
                            }
                        }
                        if (!movesHere.isEmpty()) {
                            ChessPiece piece = movesHere.getFirst();
                            move = new ChessMove(new Integer[]{piece.getRow(), piece.getColumn(), i, j}, piece);
                            if (endSearch()) {
                                return move;
                            }
                        }
                    }
                } else if (board.getPiece(i, j).getPlayerID() != ID) {
                    Set<ChessPiece> movesHere = board.getPossibleMoves(i, j);
                    if (!movesHere.isEmpty()) {
                        willKill = true;
                        ChessPiece piece = List.copyOf(movesHere).getFirst();
                        move = new ChessMove(new Integer[]{piece.getRow(), piece.getColumn(), i, j}, piece);
                        if (endSearch()) {
                            return move;
                        }
                    }
                }
            }
        }
        return move;
    }

    private static boolean endSearch() {
        return Math.random() < 0.1;
    }
}
