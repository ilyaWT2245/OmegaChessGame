package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.ChessPlayer;

public abstract class BoardOutput {
    public abstract void showBoard(ChessBoard board);
    public abstract void check(ChessPlayer player);
    public abstract void mate(ChessPlayer player);
    public abstract void pat();
    public abstract void endGame();
}
