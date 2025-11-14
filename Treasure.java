package com.comp301.a08dungeon.model.pieces;

public class Treasure extends APiece {
  private int value;

  public Treasure() {
    super("Treasure", "QuestionBlock3DWorld.jpg");
    value = 100;
  }

  public int getValue() {
    return value;
  }
}
