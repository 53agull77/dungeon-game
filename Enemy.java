package com.comp301.a08dungeon.model.pieces;

public class Enemy extends APiece implements MovablePiece {

  public Enemy() {
    super("Enemy", "bowser.jpg");
  }

  @Override
  public CollisionResult collide(Piece other) {
    if (other == null) { // Enemy goes into empty space (no collision)
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    } else if (other instanceof Treasure) {
      // This "eats" up the treasure, making it unable to be collected by the Hero.
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    } else if (other instanceof Hero) {
      return new CollisionResult(0, CollisionResult.Result.GAME_OVER);
    } else if (other instanceof Exit) {
      // Enemy cannot collide with the exit (essentially unable to escape)
      throw new IllegalArgumentException("Enemy cannot run into exit.");
    } else { // This is when the Enemy runs into a wall (should NOT collide with the wall)
      throw new IllegalArgumentException("Enemy cannot run into wall or unknown piece.");
    }
  }
}
