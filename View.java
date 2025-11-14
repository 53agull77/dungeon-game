package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.Observer;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class View implements FXComponent, Observer {
  private final Controller controller;
  private final Model model;
  private final StackPane root;
  private final TitleScreenView titleScreenView;
  private final GameView gameView;

  public View(Controller controller, Model model) {
    this.controller = controller;
    this.model = model;
    this.titleScreenView = new TitleScreenView(controller, model);
    this.gameView = new GameView(controller, model);
    this.root = new StackPane();
    update();
  }

  public Parent render() {
    return root;
  }

  @Override
  public void update() {
    root.getChildren().clear();
    if (model.getStatus() == Model.STATUS.END_GAME) {
      root.getChildren().add(titleScreenView.render());
    } else {
      root.getChildren().add(gameView.render());
    }
  }
}
