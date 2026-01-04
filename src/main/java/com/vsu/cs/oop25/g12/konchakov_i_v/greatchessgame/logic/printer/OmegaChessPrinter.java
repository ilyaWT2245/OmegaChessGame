package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.printer;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.*;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.ChampionPiece;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega.WizardPiece;

public class OmegaChessPrinter implements PiecePrinter{
    @Override
    public String pieceToString(ChessPiece piece) {
        if (piece == null) return "   ";
        String id = String.valueOf(piece.getPlayerID());
        switch (piece) {
            case BishopPiece bishopPiece -> {
                return "B " + id;
            }
            case ChampionPiece championPiece -> {
                return "C " + id;
            }
            case KingPiece kingPiece -> {
                return "K " + id;
            }
            case KnightPiece knightPiece -> {
                return "Kn" + id;
            }
            case PawnPiece pawnPiece -> {
                return "P " + id;
            }
            case QueenPiece queenPiece -> {
                return "Q " + id;
            }
            case RookPiece rookPiece -> {
                return "R " + id;
            }
            case WizardPiece wizardPiece -> {
                return "W " + id;
            }
            default -> {
                return "???";
            }
        }
    }
}
