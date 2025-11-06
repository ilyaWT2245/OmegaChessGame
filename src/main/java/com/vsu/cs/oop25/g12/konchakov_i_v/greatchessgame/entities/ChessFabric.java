package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.entities;

import java.util.Map;

public abstract class ChessFabric {
    ChessBoard board;
    Map<String, ChessPiece> pieces;

    abstract void createBoard();

    abstract void setPieces();
}
