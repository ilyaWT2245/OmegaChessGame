package com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame.logic;

public class WrongNumberOfStrategies extends RuntimeException {
    public WrongNumberOfStrategies(String message) {
        super(message);
    }

    public WrongNumberOfStrategies(int expected, int given) {
        this("Количество стратегий не соответствует кол-ву игроков (" + expected + "). Дано: " + given);
    }
}
