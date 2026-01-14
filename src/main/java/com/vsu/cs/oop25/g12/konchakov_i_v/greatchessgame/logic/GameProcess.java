package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.OmegaChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.OmegaMovesCalculator;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.BotMoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.MoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer.*;

public class GameProcess {
    public static void main(String[] args) throws InterruptedException {
        Game game = new Game(
                new OmegaChessBoard(),
                new OmegaMovesCalculator(),
                new BoardPrinter(new OmegaChessPrinterUnicode())
                , new MoveStrategy[]{new BotMoveStrategy(), new BotMoveStrategy()}
        );
        game.startGame();
    }
}
