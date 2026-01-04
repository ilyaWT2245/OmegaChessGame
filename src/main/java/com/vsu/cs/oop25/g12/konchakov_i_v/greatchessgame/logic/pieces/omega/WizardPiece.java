package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.omega;

import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.MovesCalculator;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.moves_calculator.OmegaMovesCalculator;
import com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic.pieces.base_game.ChessPiece;

public class WizardPiece extends ChessPiece {
    public WizardPiece(int playerID) {
        super(playerID);
    }

    @Override
    public boolean markPossibleMoves(MovesCalculator calculator) {
        if (calculator instanceof OmegaMovesCalculator) {
            return ((OmegaMovesCalculator) calculator).calculateForWizard(this);
        }
        return false;
    }
}
