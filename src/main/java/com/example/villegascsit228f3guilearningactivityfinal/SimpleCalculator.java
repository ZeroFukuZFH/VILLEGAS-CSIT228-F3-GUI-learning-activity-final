package com.example.villegascsit228f3guilearningactivityfinal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SimpleCalculator extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(SimpleCalculator.class.getResource("/simple-calculator.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        stage.setTitle("Simple Calculator");
        stage.setScene(scene);
        stage.show();
    }
}
