package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.*;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.ChampionPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.WizardPiece;

public class OmegaChessPrinterUnicode implements PiecePrinter{
    @Override
    public String pieceToString(ChessPiece piece) {
        if (piece == null) return "   ";
        int id = piece.getPlayerID();
        switch (piece) {
            case BishopPiece bishopPiece -> {
                return (id == 0) ? " ♗ " : " ♝ ";
            }
            case ChampionPiece championPiece -> {
                return (id == 0) ? " ☖ " : " ☗ ";
            }
            case KingPiece kingPiece -> {
                return (id == 0) ? " ♔ " : " ♚ ";
            }
            case KnightPiece knightPiece -> {
                return (id == 0) ? " ♘ " : " ♞ ";
            }
            case PawnPiece pawnPiece -> {
                return (id == 0) ? " ♙ " : " ♟ ";
            }
            case QueenPiece queenPiece -> {
                return (id == 0) ? " ♕ " : " ♛ ";
            }
            case RookPiece rookPiece -> {
                return (id == 0) ? " ♖ " : " ♜ ";
            }
            case WizardPiece wizardPiece -> {
                return (id == 0) ? " ⚐ " : " ⚑ ";
            }
            default -> {
                return "???";
            }
        }
    }
}
