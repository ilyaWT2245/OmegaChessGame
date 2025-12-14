package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.KingPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer.*;

import java.util.*;

public class GameProcess {
    static ChessBoard board;
    static Queue<ChessPlayer> players;
    static Scanner sc = null;
    static PiecePrinter printer;
    public static void main(String[] args) {
        initGame();
        // цикл игры
        while (true) {
            printBoard(printer);
            Integer[] move = getMoveFromSystemInput();
            assert players.peek() != null;
            players.peek().moves.add(move);
            for (ChessPlayer player : players) {
                System.out.println(player.getID());
            }

            nextPlayer();
        }
    }

    public static void initGame() {
        printer = new OmegaChessPrinterUnicode();
        board = new OmegaChessBoard();
        // ставим фигуры
        board.placePiecesForGame();
        players = new LinkedList<>();
        // тут ставятся короли, и каждый привязывается к отдельному игроку
        for (KingPiece king : board.placeKings()) {
            players.add(ChessPlayer.createNewPlayer(king));
        }
        // расчет всех ходов
        calculateMoves(false);
    }

    public static void nextPlayer() {
        ChessPlayer p = players.poll();
        players.add(p);
    }

    public static void calculateMoves(boolean doClear) {
        // очистка прошлых возможных ходов
        if (doClear) {
            for (int i = 0; i < board.getHeight(); i++) {
                for (int j = 0; j < board.getWidth(); j++) {
                    board.clearPossibleMovesInCell(i, j);
                }
            }
        }
        // добавление новых
        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                board.markMovesForPiece(i, j);
            }
        }
    }

    public static Integer[] getMoveFromSystemInput() {
        while (true) {
            System.out.println("Введите ход: ");
            if (sc == null) sc = new Scanner(System.in);
            String[] cells = sc.nextLine().strip().toLowerCase().split(" ");
            try {
                return parseOmegaChessMoves(new Integer[4], cells);
            } catch (RuntimeException _) {
                System.out.println("Невалидный ход!");
            }
        }

    }

    public static Integer[] parseOmegaChessMoves(Integer[] move, String[] cells) {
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
                row = 10 - ((int) cell.charAt(1) % 48 + 1);
                col = (int) cell.charAt(0) % 97 + 1;
            }
            move[i * 2] = row;
            move[i * 2 + 1] = col;
        }
        return move;
    }

    public static void printBoard(PiecePrinter printer) {
        if (board == null) return;
        StringBuilder sb = new StringBuilder();
        sb.append("-------");
        sb.append("      ".repeat(Math.max(0, board.getWidth() - 2))).deleteCharAt(sb.length() - 1);
        sb.append("-------").append("\n");
        sb.append("|").append(" ").append(printer.pieceToString(board.getPiece(0, 0))).append(" ").append("|");
        char c = 'A';
        for (int i = 0; i < board.getWidth() - 2; i++) {
            sb.append("  ").append(c++).append("   ");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append("|").append(" ").append(printer.pieceToString(board.getPiece(0, 11))).append(" ").append("|").append("\n");
        for (int i = 1; i < board.getHeight() - 1; i++) {
            sb.append(i != 1 ? "      " : "------").append("------".repeat(Math.max(0, board.getWidth() - 2))).append(i != 1 ? "-" : "-------").append("\n");
            sb.append("    ").append(10 - i).append(" ");
            for (int j = 1; j < board.getWidth() - 1; j++) {
                sb.append("|").append(" ").append(printer.pieceToString(board.getPiece(i, j))).append(" ");
            }
            sb.append("|").append(" ").append(10 - i).append("\n");
        }
        sb.append("------").append("------".repeat(Math.max(0, board.getWidth() - 2))).append("-------").append("\n");
        sb.append("|").append(" ").append(printer.pieceToString(board.getPiece(11, 0))).append(" ").append("|");
        c = 'A';
        for (int i = 0; i < board.getWidth() - 2; i++) {
            sb.append("  ").append(c++).append("   ");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append("|").append(" ").append(printer.pieceToString(board.getPiece(11, 11))).append(" ").append("|").append("\n");
        sb.append("-------");
        sb.append("      ".repeat(Math.max(0, board.getWidth() - 2))).deleteCharAt(sb.length() - 1);
        sb.append("-------").append("\n");
        System.out.println(sb);
    }
}
