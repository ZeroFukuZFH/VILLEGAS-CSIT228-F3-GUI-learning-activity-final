package com.example.villegascsit228f3guilearningactivityfinal;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class NumberCounterController {
    public Label countLabel;
    private int count;
    @FXML
    public void onIncrease(){
        count++;
        countLabel.setText(String.valueOf(count));
    }

    @FXML
    public void onDecrease(){
        count--;
        countLabel.setText(String.valueOf(count));
    }
}
