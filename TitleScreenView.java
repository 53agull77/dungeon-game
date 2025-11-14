package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TitleScreenView implements FXComponent {
  private final Controller controller;
  private final Model model;

  public TitleScreenView(Controller controller, Model model) {
    this.controller = controller;
    this.model = model;
  }

  @Override
  public Parent render() {
    VBox root = new VBox(20);
    root.setAlignment(Pos.CENTER);
    root.getStyleClass().add("title-screen");

    Label title = new Label("Dungeon Crawler");
    title.getStyleClass().add("title");

    Label highScoreLabel = new Label("High Score: " + model.getHighScore());
    highScoreLabel.getStyleClass().add("score-label");

    Label lastScoreLabel = new Label("Last Score: " + model.getCurScore());
    lastScoreLabel.getStyleClass().add("score-label");

    Label authorLabel = new Label("By Matthew Chung");
    authorLabel.getStyleClass().add("credit");

    Button startButton = new Button("Start Game");
    startButton.getStyleClass().add("start-button");
    startButton.setOnAction(e -> { controller.startGame();});

    root.getChildren().addAll(title, highScoreLabel, lastScoreLabel, authorLabel, startButton);

    StackPane wrapper = new StackPane(root);
    wrapper.setPrefSize(800, 800); // Default window size
    return wrapper;
  }
}
