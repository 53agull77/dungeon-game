package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.board.Posn;
import com.comp301.a08dungeon.model.pieces.Piece;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GameView implements FXComponent {
  private final Controller controller;
  private final Model model;
  private final Image defaultImage;

  public GameView(Controller controller, Model model) {
    this.controller = controller;
    this.model = model;
    this.defaultImage = new Image("cloud-super-mario-cloud-pixel-art-free-vector.jpg");
  }

  @Override
  public Parent render() {
    BorderPane root = new BorderPane();
    root.getStyleClass().add("game-view");

    // Scoreboard
    HBox scoreboard = new HBox(20);
    scoreboard.setAlignment(Pos.CENTER_RIGHT);

    Label currentScore = new Label("Current Score: " + model.getCurScore());
    currentScore.getStyleClass().add("score-label");
    Label highScore = new Label("High Score: " + model.getHighScore());
    highScore.getStyleClass().add("score-label");

    scoreboard.getChildren().addAll(currentScore, highScore);
    root.setTop(scoreboard);

    // Dungeon board
    GridPane boardGrid = new GridPane();
    boardGrid.setHgap(0);
    boardGrid.setVgap(0);
    boardGrid.getStyleClass().add("grid-pane");

    for (int row = 0; row < model.getHeight(); row++) {
      for (int column = 0; column < model.getWidth(); column++) {
        Piece piece = model.get(new Posn(row, column));
        ImageView imageView;

        if (piece != null) {
          Image image = new Image(piece.getResourcePath());
          imageView = new ImageView(image);
        } else {
          imageView = new ImageView(defaultImage); //Add a default block image here.
        }

        imageView.setFitHeight(32);
        imageView.setFitWidth(32);

        boardGrid.add(imageView, column, row); // GridPane goes column first, then row
      }
    }

    root.setCenter(boardGrid);

    // Movement keys
    VBox controls = new VBox(5);
    controls.setAlignment(Pos.CENTER);

    HBox moveButtons = new HBox(5);
    moveButtons.setAlignment(Pos.CENTER);

    Button upButton = new Button("Up");
    upButton.setOnAction(e -> controller.moveUp());

    Button downButton = new Button("Down");
    downButton.setOnAction(e -> controller.moveDown());

    Button leftButton = new Button("Left");
    leftButton.setOnAction(e -> controller.moveLeft());

    Button rightButton = new Button("Right");
    rightButton.setOnAction(e -> controller.moveRight());

    VBox vertical = new VBox(5, upButton, downButton);
    vertical.setAlignment(Pos.CENTER);

    HBox horizontal = new HBox(5, leftButton, rightButton);
    horizontal.setAlignment(Pos.CENTER);

    moveButtons.getChildren().addAll(vertical, horizontal);
    controls.getChildren().add(moveButtons);
    // moveButtons.getStyleClass().add("button");

    root.setBottom(controls);

    return root;
  }
}
