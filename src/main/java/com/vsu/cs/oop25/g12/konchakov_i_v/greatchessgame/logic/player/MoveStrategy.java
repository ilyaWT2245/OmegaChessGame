package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.WrappedBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;

public interface MoveStrategy {
    public ChessMove thinkMove(WrappedBoard board, int ID);
}
