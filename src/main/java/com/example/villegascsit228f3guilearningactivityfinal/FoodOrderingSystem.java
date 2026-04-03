package com.example.villegascsit228f3guilearningactivityfinal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FoodOrderingSystem extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(FoodOrderingSystem.class.getResource("/food-ordering-system.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Food Ordering System");
        stage.setScene(scene);
        stage.show();
    }
}
