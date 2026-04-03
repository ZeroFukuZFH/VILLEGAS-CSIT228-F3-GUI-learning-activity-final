package com.example.villegascsit228f3guilearningactivityfinal;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;

public class FoodOrderingSystemController {
    public CheckBox cPizza,cSundae,cTea,cSoftDrinks,cFries,cBurger;
    public RadioButton rbNone,rb5,rb10,rb15;
    @FXML
    public void onButtonOrderClick(){
        double totalAmount = 0.00;
        if(cPizza.isSelected()) totalAmount += 100.00;
        if(cSundae.isSelected()) totalAmount += 80.00;
        if(cTea.isSelected()) totalAmount += 65.00;
        if(cSoftDrinks.isSelected()) totalAmount += 55.00;
        if(cFries.isSelected()) totalAmount += 50.00;
        if(cBurger.isSelected()) totalAmount += 40.00;
        if(rb10.isSelected()) totalAmount *= 0.9;
        if(rb5.isSelected()) totalAmount *= 0.95;
        if (rb15.isSelected()) totalAmount *= 0.85;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("The total price is Php " + String.format("%.2f",totalAmount));
        alert.show();
    }
}
