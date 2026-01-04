package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer;


import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.BoardOutput;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.ChessPlayer;

public class BoardPrinter extends BoardOutput {
    PiecePrinter printer = new OmegaChessPrinter();

    public BoardPrinter() {
    }

    public BoardPrinter(PiecePrinter printer) {
        this.printer = printer;
    }

    @Override
    public void showBoard(ChessBoard board) {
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

    @Override
    public void check(ChessPlayer player) {
        System.out.println("Поставлен шах игроку " + (player.getID() + 1));
    }

    @Override
    public void mate(ChessPlayer player) {
        System.out.println("Поставлен мат игроку " + (player.getID() + 1));
    }

    @Override
    public void pat() {
        System.out.println("Пат!");
    }

    @Override
    public void endGame() {
        System.out.println("Игра окончена!");
    }
}
