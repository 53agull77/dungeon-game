package com.comp301.a08dungeon.view;

import javafx.application.Application;
import javafx.stage.Stage;
import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.controller.ControllerImpl;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.ModelImpl;
import com.comp301.a08dungeon.view.View;
import javafx.scene.Scene;

public class AppLauncher extends Application {
  @Override
  public void start(Stage stage) {
    // Set the window title
    stage.setTitle("Matthew's Dungeon Crawler");
    Model model = new ModelImpl(8, 8);
    model.startGame();
    Controller controller = new ControllerImpl(model);
    View view = new View(controller, model);
    model.addObserver(view);

    Scene scene = new Scene(view.render(), 800, 800);
    scene.getStylesheets().add("dungeon.css");
    stage.setScene(scene);
    stage.show();

  }
}
