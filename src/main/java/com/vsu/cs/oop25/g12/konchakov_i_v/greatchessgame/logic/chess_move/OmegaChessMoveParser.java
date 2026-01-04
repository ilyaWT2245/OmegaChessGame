package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move;

public class OmegaChessMoveParser{
    public static Integer[] parse(Integer[] move, String[] cells) {
        if (move.length / 2 != cells.length) {
            throw new RuntimeException();
        }

        for (int i = 0; i < cells.length; i++) {
            String cell = cells[i];
            int row, col;
            if (cell.charAt(0) == 'w') {
                col = switch (cell.charAt(1)) {
                    case '1' -> {
                        row = 11;
                        yield 0;
                    }
                    case '2' -> {
                        row = 11;
                        yield 11;
                    }
                    case '3' -> {
                        row = 0;
                        yield 11;
                    }
                    case '4' -> {
                        row = 0;
                        yield 0;
                    }
                    default -> throw new RuntimeException();
                };
            } else {
                if (cell.charAt(0) < 'a' || cell.charAt(0) > 'j') throw new RuntimeException();
                if (cell.charAt(1) < '0' || cell.charAt(1) > '9') throw new RuntimeException();
                row = 10 - ((int) cell.charAt(1) % 48);
                col = (int) cell.charAt(0) % 97 + 1;
            }
            move[i * 2] = row;
            move[i * 2 + 1] = col;
        }
        return move;
    }
}
