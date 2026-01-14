package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.WrappedBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.OmegaChessMoveParser;

import java.util.Scanner;

public class PlayerOmegaMoveStrategy implements MoveStrategy{
    @Override
    public ChessMove thinkMove(WrappedBoard board, int ID) {
        return new ChessMove(getMoveFromSystemInput()); // TODO: iliak|05.01.2026|здесь захардкожено, что идет вывод информации в консоль
    }

    public Integer[] getMoveFromSystemInput() {
        while (true) {
            Scanner sc = new Scanner(System.in);
            String[] cells = sc.nextLine().strip().toLowerCase().split(" ");
            try {
                return OmegaChessMoveParser.parse(new Integer[4], cells);
            } catch (RuntimeException _) {
                System.out.println("Невалидный ход!");
            }
        }

    }
}
