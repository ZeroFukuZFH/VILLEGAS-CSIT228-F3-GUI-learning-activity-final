package com.example.villegascsit228f3guilearningactivityfinal;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SimpleCalculatorController implements Initializable {
    public TextField tfNumber1, tfNumber2;
    public Character[] operations = {'+','-','*','/'};
    public ComboBox<Character> cbOperations;
    public Label lblResult;
    @FXML
    public void onButtonComputeClick() {
        if(tfNumber1.getText().isEmpty() || tfNumber2.getText().isEmpty()){
            return;
        }

        try {
            Double num1 = Double.parseDouble(tfNumber1.getText().trim());
            Double num2 = Double.parseDouble(tfNumber2.getText().trim());

            switch (cbOperations.getValue()) {
                case '+' -> lblResult.setText(String.valueOf(num1 + num2));
                case '-' -> lblResult.setText(String.valueOf(num1 - num2));
                case '*' -> lblResult.setText(String.valueOf(num1 * num2));
                case '/' -> {
                    if (num2 == 0){
                        lblResult.setText("cannot divide by 0");
                    } else {
                        lblResult.setText(String.valueOf(num1 / num2));
                    }
                }
            }
        } catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Input Valid Type");
            alert.show();
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbOperations.getItems().addAll(operations);
    }
}
