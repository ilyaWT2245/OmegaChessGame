package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.KingPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.PawnPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.BotMoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.ChessPlayer;

import java.util.*;

public class Game {
    private final ChessBoard board;
    private final MovesCalculator calculator;
    private final Queue<ChessPlayer> players;
    private Scanner sc = null;
    private final BoardOutput boardOutput;


    public Game(ChessBoard board, MovesCalculator calculator, BoardOutput boardOutput) {
        this.board = board;
        this.calculator = calculator;
        this.boardOutput = boardOutput;
        calculator.setBoard(board);
        // ставим фигуры(кроме королей)
        board.placePiecesForGame();
        this.players = new LinkedList<>();
        // тут ставятся короли, и каждый привязывается к отдельному игроку
        for (KingPiece king : board.placeKings()) {
            players.add(ChessPlayer.createNewPlayer(king));
        }
        // расчет всех ходов
        calculateMoves(false);
    }

    public void playPlayerVPlayer() {
        if (players.isEmpty()) {
            return;
        }
        while (true) {
            ChessPlayer activePlayer = players.peek();
            // вывод доски
            boardOutput.showBoard(board);
            // получить ход игрока
//            Integer[] move;
            assert activePlayer != null;
            ChessMove move = activePlayer.makeMove(board);
            // совершение хода
            board.removePiece(move.getFromRow(), move.getFromCol());
            if (board.getPiece(move.getToRow(), move.getToCol()) != null) {
                activePlayer.takenPieces.add(board.getPiece(move.getToRow(), move.getToCol()));
            }
            board.movePiece(move.getPiece(), move.getToRow(), move.getToCol());

            // взятеи на проходе
            if (move.getPiece() instanceof PawnPiece && board.doesKillEnPassant(move.getToRow(), move.getToCol())) {
                ChessPiece pawn = board.getEnPassant();
                board.removePiece(pawn.getRow(), pawn.getColumn());
            }

            // определения, если фигуру можно будет взять на проходе на след ходу
            board.setEnPassant(move.getPiece() instanceof PawnPiece
                    && Math.abs(move.getFromRow() - move.getToRow()) > 1 ? move.getPiece() : null);// проверка взятия на проходе

            // рокировка
            if (move.getPiece() instanceof KingPiece && Math.abs(move.getFromCol() - move.getToCol()) > 1) {
                if (move.getFromCol() - move.getToCol() < 0) {
                    int rookRow = move.getToRow(), rookCol = move.getToCol() + 1;
                    ChessPiece rook = board.getPiece(rookRow, rookCol);
                    board.removePiece(rookRow, rookCol);
                    board.placePiece(rook, rookRow, rookCol - 2);
                } else {
                    int rookRow = move.getToRow(), rookCol = move.getToCol() - 2;
                    ChessPiece rook = board.getPiece(rookRow, rookCol);
                    board.removePiece(rookRow, rookCol);
                    board.placePiece(rook, rookRow, rookCol + 3);
                }
            }

            // проверка на пат
            if (!calculateMoves(true)) {
                move.setPat();
                activePlayer.moves.add(move);
                boardOutput.pat();
                break;
            }

            // проверка, провафлил ли игрок свой шах
            // то есть поставлен ли ему шах после его же хода, или если он не избавился от него
            // (автоматический проигрыш)
            if (isCheck(activePlayer)) {
                move.setCheck();
                move.setMate();
                activePlayer.moves.add(move);
                boardOutput.check(activePlayer);
                boardOutput.mate(activePlayer);
                boardOutput.endGame();
                break;
            }

            for (ChessPlayer p : players) {
                if (isCheck(p)) {
                    boardOutput.check(p);
                    move.setCheck();
//                    if (isMate(p)) {
//                        printMate(p);
//                        printEndGame();
//                        break;
//                    }
                }
            }

            activePlayer.moves.add(move);

            // переход к след игроку
            nextPlayer();
        }
    }

    public void playPlayerVBot() {
        assert players.peek() != null;
        players.peek().setStrategy(new BotMoveStrategy());
    }

    public void nextPlayer() {
        ChessPlayer p = players.poll();
        players.add(p);
    }

    public boolean calculateMoves(boolean doClear) {
        // очистка прошлых возможных ходов
        if (doClear) {
            for (int i = 0; i < board.getHeight(); i++) {
                for (int j = 0; j < board.getWidth(); j++) {
                    board.clearPossibleMovesInCell(i, j);
                }
            }
        }
        // добавление новых
        boolean isThereAnyMoves = false;
        int a = 0;
        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                ChessPiece piece = board.getPiece(i, j);
                if (piece != null && !(piece instanceof KingPiece)) {
                    isThereAnyMoves = piece.markPossibleMoves(calculator) || isThereAnyMoves;
                }
            }
        }
        // отдельный расчет ходов королей, изза существования правил рокировки
        for (ChessPlayer p : players) {
            p.getKing().markPossibleMoves(calculator);
            isThereAnyMoves = p.getKing().markPossibleMoves(calculator) || isThereAnyMoves;
        }
        return isThereAnyMoves;
    }

    public boolean isCheck(ChessPlayer forPlayer) {
        return !board.getPossibleMoves(
                        forPlayer.getKing().getRow(),
                        forPlayer.getKing().getColumn())
                .isEmpty();
    }

    public boolean isMate(ChessPlayer forPlayer) {
        ChessPiece king = forPlayer.getKing();
        int row = king.getRow(), col = king.getColumn();

        if (!canBeKilledInThisCell(row, col, king.getPlayerID())) {
            return false;
        }

        int newRow = row - 1, newCol = col - 1;

        return true;
    }

//    private boolean canKingMove(int newRow, int newCol, ChessPlayer player) {
//        ChessPiece king = player.getKing();
//        int kingRow = king.getRow(), kingCol = king.getColumn();
//        if (!isOut(newRow, newCol)) {
//            ChessPiece piece = board.getPiece(newRow, newCol);
//            if (piece == null || piece.getPlayerID() != king.getPlayerID()) {
//                board.movePiece(king, newRow, newCol);
//                calculateMoves(true);
//                // TODO: желательно дописать, но я не знаб ;(
//            }
//        }
//        return false;
//    }
//
//    private boolean isOut(int row, int col) {
//        return row == 0 || row == board.getHeight() || col == 0 || col == board.getWidth();
//    }

    private boolean canBeKilledInThisCell(int row, int column, int playerID) {
        for (ChessPiece piece : board.getPossibleMoves(row, column)) {
            if (piece.getPlayerID() == playerID) continue;
            boolean canBeKilled = false;
            for (ChessPiece pieceOuter : board.getPossibleMoves(piece.getRow(), piece.getColumn())) {
                if (pieceOuter.getPlayerID() == playerID) {
                    canBeKilled = true;
                    break;
                }
            }
            if (!canBeKilled) {
                return true;
            }
        }
        return false;
    }
}
