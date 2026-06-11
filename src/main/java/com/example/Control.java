package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class Control {

    @FXML
    private TextField txtNameXZ; // Эхний катет (X эсвэл Z)

    @FXML
    private TextField txtNameY;  // Хоёр дахь катет (Y)

    @FXML
    void onButtonClick(ActionEvent event) {
        try {
            // 1. Текст талбаруудаас утгыг авч, бутархай тоо (double) руу хөрвүүлнэ
            double a = Double.parseDouble(txtNameXZ.getText());
            double b = Double.parseDouble(txtNameY.getText());

            // 2. Пифагорын теоремоор гипотенузыг олно
            double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

            // 3. Таслалаас хойш 1 оронгийн нарийвчлалтай форматлана
            String result = String.format("%.1f", c);

            // 4. Үр дүнг Alert цонхоор харуулах (эсвэл консол дээр: System.out.println(result);)
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Үр дүн");
            alert.setHeaderText(null);
            alert.setContentText("Гипотенуз: " + result);
            alert.showAndWait();

        } catch (NumberFormatException e) {
            // Хэрэв хэрэглэгч тоо биш тэмдэгт оруулбал алдаа заана
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Алдаа");
            alert.setHeaderText(null);
            alert.setContentText("Катетуудын утгыг зөв тоон форматаар оруулна уу!");
            alert.showAndWait();
        }
    }
}