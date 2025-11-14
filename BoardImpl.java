package com.comp301.a08dungeon.model.board;

import com.comp301.a08dungeon.model.pieces.*;

import java.util.*;

public class BoardImpl implements Board {
  private final int width;
  private final int height;
  private final Piece[][] board;
  private Piece hero;
  private Random random;
  private List<Enemy> enemies;
  private int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

  public BoardImpl(int width, int height) {
    this.width = width;
    this.height = height;
    board = new Piece[height][width];
    random = new Random();
    enemies = new ArrayList<>();
  }

  public BoardImpl(Piece[][] board) {
    this.board = board;
    height = board.length;
    width = board[0].length;
    random = new Random();
    enemies = new ArrayList<>();
    for (int i = 0; i < height; i++) {
      for (int j = 0; j < width; j++) {
        if (board[i][j] instanceof Hero) {
          hero = board[i][j];
        } else if (board[i][j] instanceof Enemy) {
          enemies.add((Enemy) board[i][j]);
        }
      }
    }
  }

  @Override
  public void init(int enemies, int treasures, int walls) {
    this.enemies.clear();
    int totalPieces = enemies + treasures + walls + 2; // The two comes from the hero and exit
    if (totalPieces > width * height) {
      throw new IllegalArgumentException("Not enough room for all pieces.");
    }
    for (int i = 0; i < height; i++) {
      for (int j = 0; j < width; j++) {
        board[i][j] = null;
      }
    }
    this.hero = new Hero();
    set(this.hero, getRandomPosition(random));

    for (int i = 0; i < enemies; i++) {
      Enemy enemy = new Enemy();
      set(enemy, getRandomPosition(random));
      this.enemies.add(enemy);
    }

    for (int i = 0; i < treasures; i++) {
      Treasure treasure = new Treasure();
      set(treasure, getRandomPosition(random));
    }

    for (int i = 0; i < walls; i++) {
      Wall wall = new Wall();
      set(wall, getRandomPosition(random));
    }
    Exit exit = new Exit();
    set(exit, getRandomPosition(random));
  }

  private Posn getRandomPosition(Random random) {
    Posn position;
    int row = random.nextInt(height);
    int column = random.nextInt(width);
    position = new Posn(row, column);
    while (get(position) != null) {
      row = random.nextInt(height);
      column = random.nextInt(width);
      position = new Posn(row, column);
    }
    return position;
  }

  @Override
  public int getWidth() {
    return width;
  }

  @Override
  public int getHeight() {
    return height;
  }

  @Override
  public Piece get(Posn posn) {
    return board[posn.getRow()][posn.getCol()];
  }

  @Override
  public void set(Piece p, Posn newPos) {
    if (p != null) {
      p.setPosn(newPos);
    }
    board[newPos.getRow()][newPos.getCol()] = p;
  }

  @Override
  public CollisionResult moveHero(int drow, int dcol) {
    Posn currentPosition = hero.getPosn();
    int newRow = currentPosition.getRow() + drow;
    int newColumn = currentPosition.getCol() + dcol;

    if (newRow < 0
            || newRow >= height
            || newColumn < 0
            || newColumn >= width
            || board[newRow][newColumn] instanceof Wall) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }

    CollisionResult heroCollision = ((Hero) hero).collide(board[newRow][newColumn]);
    board[currentPosition.getRow()][currentPosition.getCol()] =
            null; // Leaves hero's old spot empty
    if (board[newRow][newColumn] instanceof Treasure) {
      board[newRow][newColumn] = null;
    }
    hero.setPosn(new Posn(newRow, newColumn));
    board[newRow][newColumn] = hero;

    if (heroCollision.getResults() == CollisionResult.Result.NEXT_LEVEL
            || heroCollision.getResults() == CollisionResult.Result.GAME_OVER) {
      return heroCollision;
    }

    // Time to move enemies!
    int points = heroCollision.getPoints();
    CollisionResult.Result result = CollisionResult.Result.CONTINUE;

    List<int[]> directionArray = new ArrayList<>(Arrays.asList(directions));
    Collections.shuffle(directionArray, random);

    for (Enemy e : enemies) {
      Posn enemyPosition = e.getPosn();
      for (int[] direction : directionArray) {
        int enemyRow = enemyPosition.getRow() + direction[0];
        int enemyColumn = enemyPosition.getCol() + direction[1];
        if (enemyRow < 0 || enemyRow >= height || enemyColumn < 0 || enemyColumn >= width) {
          continue;
        }
        Piece destination = board[enemyRow][enemyColumn];
        if (destination instanceof Wall
                || destination instanceof Exit
                || destination instanceof Enemy) {
          continue;
        }
        CollisionResult enemyCollision = e.collide(destination);
        board[enemyPosition.getRow()][enemyPosition.getCol()] = null;
        if (destination instanceof Treasure) {
          board[enemyRow][enemyColumn] = null;
        }
        e.setPosn(new Posn(enemyRow, enemyColumn));
        board[enemyRow][enemyColumn] = e;

        if (destination instanceof Hero) {
          result = CollisionResult.Result.GAME_OVER;
        }
        break;
      }

      if (result == CollisionResult.Result.GAME_OVER) {
        break;
      }
    }
    return new CollisionResult(points, result);
  }
}
