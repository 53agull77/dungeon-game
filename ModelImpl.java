package com.comp301.a08dungeon.model;

import com.comp301.a08dungeon.model.board.Board;
import com.comp301.a08dungeon.model.board.BoardImpl;
import com.comp301.a08dungeon.model.board.Posn;
import com.comp301.a08dungeon.model.pieces.CollisionResult;
import com.comp301.a08dungeon.model.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model {
    private final Board board;
    private final List<Observer> observers;
    private int curScore;
    private int highScore;
    private STATUS status;
    private int level;

    public ModelImpl(int width, int height) {
        this.board = new BoardImpl(width, height);
        this.curScore = 0;
        this.highScore = 0;
        this.status = STATUS.END_GAME;
        this.level = 0;
        this.observers = new ArrayList<>();
    }

    public ModelImpl(Board board) {
        this.board = board;
        this.curScore = 0;
        this.highScore = 0;
        this.status = STATUS.END_GAME;
        this.level = 0;
        this.observers = new ArrayList<>();
    }

    @Override
    public int getWidth() {
        return board.getWidth();
    }

    @Override
    public int getHeight() {
        return board.getHeight();
    }

    @Override
    public Piece get(Posn p) {
        return board.get(p);
    }

    @Override
    public int getCurScore() {
        return curScore;
    }

    @Override
    public int getHighScore() {
        return highScore;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public STATUS getStatus() {
        return status;
    }

    @Override
    public void startGame() {
        this.curScore = 0;
        this.level = 1;
        this.status = STATUS.IN_PROGRESS;
        try {
            board.init(level + 1, 2, 2); // 2 enemies (level+1), 2 treasures, 2 walls minimum
        } catch (IllegalArgumentException e) {
            endGame();
        }
        notifyObservers();
    }

    @Override
    public void endGame() {
        this.status = STATUS.END_GAME;
        if (curScore > highScore) {
            highScore = curScore;
        }
        notifyObservers();
    }

    @Override
    public void moveUp() {
        moveMethod(-1, 0);
    }

    @Override
    public void moveDown() {
        moveMethod(1, 0);
    }

    @Override
    public void moveLeft() {
        moveMethod(0, -1);
    }

    @Override
    public void moveRight() {
        moveMethod(0, 1);
    }

    private void moveMethod(int drow, int dcol) {
        CollisionResult result = board.moveHero(drow, dcol);
        if (result != null) {
            curScore += result.getPoints();
            if (result.getResults() == CollisionResult.Result.NEXT_LEVEL) {
                level++;
                int enemies = level + 1;
                int treasures = 2;
                int walls = 2;
                int totalPieces = enemies + treasures + walls + 2; // The two comes from the hero and exit
                if (totalPieces > getWidth() * getHeight()) {
                    endGame();
                    return;
                } else {
                    board.init(enemies, treasures, walls);
                }
            } else if (result.getResults() == CollisionResult.Result.GAME_OVER) {
                endGame();
                return;
            }
        }
        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        if (o != null) {
            observers.add(o);
        }
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }
}
