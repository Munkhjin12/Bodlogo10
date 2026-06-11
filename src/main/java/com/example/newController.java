package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class newController {

    @FXML
    private Label result7030;
     @FXML
    private Label result7091;
    @FXML
    private Label result7116;

    @FXML
    private Label result7060; // том үсэг

    @FXML
    private Label result7101; // их тоо
    @FXML
    private Label result7098;

    @FXML
    private Label result7078; // нийлбэр


    @FXML
    private TextField txt7030;
    @FXML
    private TextField txt7116; 
    @FXML
    private TextField txt7091; 

    @FXML
    private TextField txt7060; // англи жижиг үсэг
    @FXML
    private TextField txt7098; // n тоо

    @FXML
    private TextField txt7101; // a,b тоонууд
      @FXML
    private TextField txt7078; // n тоо
    @FXML
    private TextField txt7122; // Y болон W оноо
    @FXML
    private Label result7122;

    @FXML
void onFind7122(ActionEvent event) {
    try {
        // Оролтын утгуудыг хоосон зайгаар нь салгаж авна
        String[] inputs = txt7122.getText().trim().split("\\s+");
        if (inputs.length < 2) {
            result7122.setText("Y болон W оноог оруулна уу!");
            return;
        }

        int y = Integer.parseInt(inputs[0]);
        int w = Integer.parseInt(inputs[1]);

        
        int maxScore = Math.max(y, w);

        
        int numerator = 6 - maxScore + 1;
        int denominator = 6;

        
        int gcd = findGCD(numerator, denominator);
        numerator /= gcd;
        denominator /= gcd;

    
        result7122.setText(numerator + "/" + denominator);

    } catch (NumberFormatException e) {
        result7122.setText("Буруу утга байна!");
    }
}


private int findGCD(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}
    @FXML
    void onFind7116(ActionEvent event) {
        try {
            int score = Integer.parseInt(txt7116.getText().trim());
            String grade;
            switch (score) {
                case 5:
                    grade = "Onts";
                    break; 
                case 4:
                    grade = "Sain";
                    break;
                case 3:
                    grade = "Dund";
                    break;
                case 2:
                    grade = "Muu";
                    break;
                default:
                    grade = "Буруу утга байна! 2-5 хооронд тоо оруулна уу.";
            }
            result7116.setText(grade);
        } catch (NumberFormatException e) {
            result7116.setText("Буруу утга байна! Тоо оруулна уу.");
        }
    }             
    @FXML
    void onSum7078(ActionEvent event) {
        try {
            int n = Integer.parseInt(txt7078.getText().trim());
            double sum = 0;
            for (int i = 1; i <= n; i += 2) {
                sum += 1.0 / (i * (i + 2));
            }
            result7078.setText(String.format("%.6f", sum));
        } catch (NumberFormatException e) {
            result7078.setText("Буруу утга байна!");
        }
    }
    @FXML 
    void onFind7091(ActionEvent event){
        try {
            int n = Integer.parseInt(txt7091.getText().trim());
            if(n<0 || n>50){
                result7091.setText("0-50 хооронд тоо оруулна уу!");
                return;
            }
            long total =  (n + 5) * (n + 4) * (n + 3) * (n + 2) * (n + 1) / 120;
            result7091.setText(String.valueOf(total));
            }
            
         catch (NumberFormatException e) {
            result7091.setText("Буруу утга байна!");
         }
    }
    @FXML
    void onFind7098(ActionEvent event) {
        try {
            long k = Long.parseLong(txt7098.getText().trim());
            long totalWays = (k + 3) * (k + 2) * (k + 1) / 6;
            result7098.setText(String.valueOf(totalWays));
            }
            
         catch (NumberFormatException e) {
            result7098.setText("Буруу утга байна!");
        }
    }
    
    
    @FXML
    void onCalculate7030(ActionEvent event) {
        try {
            String input = txt7030.getText().trim();
            
            String[] tokens = input.split("[,\\s]+"); 
            
            if (tokens.length >= 2) {
                double x = Double.parseDouble(tokens[0]);
                double y = Double.parseDouble(tokens[1]);
                
                
                double z = Math.sqrt(x * x + y * y);
                
                
                result7030.setText(String.format("%.2f", z));
            } else {
                result7030.setText("2 тоо оруулна уу! (Жишээ: 3 4)");
            }
        } catch (NumberFormatException e) {
            result7030.setText("Буруу утга байна!");
        }
    }

   
    @FXML
    void onConvert7060(ActionEvent event) {
        String input = txt7060.getText().trim();
        if (!input.isEmpty()) {
            String upperCase = input.toUpperCase();
            result7060.setText(upperCase);
        } else {
            result7060.setText("Үсэг оруулна уу!");
        }
    }

    
    @FXML
    void onFindMax7101(ActionEvent event) {
        try {
            String input = txt7101.getText().trim();
            String[] tokens = input.split("[,\\s]+");
            
            if (tokens.length >= 2) {
                int a = Integer.parseInt(tokens[0]);
                int b = Integer.parseInt(tokens[1]);
                
                int max = Math.max(a, b);
                result7101.setText(String.valueOf(max));
            } else {
                result7101.setText("2 тоо оруулна уу!");
            }
        } catch (NumberFormatException e) {
            result7101.setText("Буруу утга байна!");
        }
    }
}