package com.comp301.a08dungeon.model.pieces;

public class Hero extends APiece implements MovablePiece {
  public Hero() {
    super("Hero", "mario.jpg");
  }

  @Override
  public CollisionResult collide(Piece other) {
    if (other == null) { // Hero goes into empty space (no collision)
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    } else if (other instanceof Treasure) {
      return new CollisionResult(((Treasure) other).getValue(), CollisionResult.Result.CONTINUE);
    } else if (other instanceof Enemy) {
      return new CollisionResult(0, CollisionResult.Result.GAME_OVER);
    } else if (other instanceof Exit) {
      return new CollisionResult(0, CollisionResult.Result.NEXT_LEVEL);
    } else if (other instanceof Wall) {
      throw new IllegalArgumentException("Hero cannot run into wall.");
    } else { // This is when the Hero runs into an unknown piece.
      throw new IllegalArgumentException("Hero cannot run into unknown piece.");
    }
  }
}
