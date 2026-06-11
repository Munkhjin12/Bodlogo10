package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtName; 
    @FXML
    private Label lblSar;  
    @FXML
    private Label lblJil;

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
        
            String input = txtName.getText().trim();
            int totalMonths = Integer.parseInt(input);
            
            
            int years = totalMonths / 12;
            int remainingMonths = totalMonths % 12;
            
            
            lblSar.setText("Сар: " + String.valueOf(remainingMonths));
            lblJil.setText("Жил: " + String.valueOf(years));
            

        } catch (NumberFormatException e) {
    
            lblSar.setText("Алдаа: Бүхэл тоо оруулна уу!");
        }
    }
}