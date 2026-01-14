package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.ChessBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.board.WrappedBoard;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.chess_move.ChessMove;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.KingPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.PawnPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.BotMoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.ChessPlayer;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.MoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.player.PlayerOmegaMoveStrategy;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer.BoardOutput;

import java.util.*;

public class Game {
    private final ChessBoard board;
    private final MovesCalculator calculator;
    private final Queue<ChessPlayer> players;
//    private Scanner sc = null;
    private final BoardOutput boardOutput;
    private final MoveStrategy[] strategies;
    // TODO: iliak|14.01.2026|вместо флага подавать стратегии

    public Game(ChessBoard board, MovesCalculator calculator, BoardOutput boardOutput) {
        this(board, calculator, boardOutput, new MoveStrategy[]{});
    }

    public Game(ChessBoard board, MovesCalculator calculator, BoardOutput boardOutput, MoveStrategy[] strategies) {
        this.board = board;
        this.calculator = calculator;
        this.boardOutput = boardOutput;
        if (strategies.length == 0) {
            this.strategies = new MoveStrategy[]{new PlayerOmegaMoveStrategy(), new PlayerOmegaMoveStrategy()};
        } else if (strategies.length != board.getNumOfPlayers()) {
            throw new WrongNumberOfStrategies(board.getNumOfPlayers(), strategies.length);
        } else {
            this.strategies = strategies;
        }
        calculator.setBoard(board);
        // ставим фигуры(кроме королей)
        board.placePiecesForGame();
        this.players = new LinkedList<>();
        // тут ставятся короли, и каждый привязывается к отдельному игроку
        List<KingPiece> kings = board.placeKings();
        for (int i = 0; i < kings.size(); i++) {
            players.add(ChessPlayer.createNewPlayer(kings.get(i), this.strategies[i]));
        }
        // расчет всех ходов
        calculateMoves(false);
    }



//    public Game(ChessBoard board, MovesCalculator calculator, BoardOutput boardOutput, boolean playAgainsBot) {
//        this(board, calculator, boardOutput);
//        this.playingAgainstBot = playAgainsBot;
//    }

//    public void startGame() {
//        if (this.playingAgainstBot) {
//            this.playPlayerVBot();
//        } else {
//            this.playPlayerVPlayer();
//        }
//    }

    public void startGame() {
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
            ChessMove move = activePlayer.makeMove(new WrappedBoard(board));
            // совершение хода
            board.removePiece(move.getStartRow(), move.getStartCol());
            if (board.getPiece(move.getEndRow(), move.getEndCol()) != null) {
                activePlayer.takenPieces.add(board.getPiece(move.getEndRow(), move.getEndCol()));
            }
            board.movePiece(move.getPiece(), move.getEndRow(), move.getEndCol());

            // взятеи на проходе
            if (move.getPiece() instanceof PawnPiece && board.doesKillEnPassant(move.getEndRow(), move.getEndCol())) {
                ChessPiece pawn = board.getEnPassant();
                board.removePiece(pawn.getRow(), pawn.getColumn());
            }

            // определения, если фигуру можно будет взять на проходе на след ходу
            board.setEnPassant(move.getPiece() instanceof PawnPiece
                    && Math.abs(move.getStartRow() - move.getEndRow()) > 1 ? move.getPiece() : null);// проверка взятия на проходе

            // рокировка
            if (move.getPiece() instanceof KingPiece && Math.abs(move.getStartCol() - move.getEndCol()) > 1) {
                this.doCastling(move);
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

    private void doCastling(ChessMove move) {
        // рокировка вправо
        if (move.getStartCol() - move.getEndCol() < 0) {
            int rookRow = move.getEndRow(), rookCol = move.getEndCol() + 1;
            ChessPiece rook = board.getPiece(rookRow, rookCol);
            board.removePiece(rookRow, rookCol);
            board.placePiece(rook, rookRow, rookCol - 2);
        } else {  // влево
            int rookRow = move.getEndRow(), rookCol = move.getEndCol() - 2;
            ChessPiece rook = board.getPiece(rookRow, rookCol);
            board.removePiece(rookRow, rookCol);
            board.placePiece(rook, rookRow, rookCol + 3);
        }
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

//    public void playAgainstBot(boolean mode) {
//        this.playingAgainstBot = mode;
//    }
}
