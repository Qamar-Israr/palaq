package com.example.palaq;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WelcomeController {

    @FXML
    private CheckBox instructionsCheckbox;

    @FXML
    private Label checkboxError;

    @FXML
    private Button nextButton;

    @FXML
    private Button closeButton;

    @FXML
    private ToggleButton themeToggle;

    @FXML
    public void initialize() {
        themeToggle.setOnAction(e -> toggleTheme());
    }

    @FXML
    private void handleNext() {
        if (!instructionsCheckbox.isSelected()) {
            checkboxError.setVisible(true);
            return;
        }
        checkboxError.setVisible(false);

        try {
            HelloApplication.loadSetupScreen();
        } catch (java.io.IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    private void toggleTheme() {
        boolean newMode = themeToggle.isSelected();
        HelloApplication.setDarkMode(newMode);

        if (newMode) {
            themeToggle.setText("☀ Light ");
        } else {
            themeToggle.setText("🌙 Dark ");
        }


        Scene scene = themeToggle.getScene();
        scene.getStylesheets().clear();
        scene.getStylesheets().add(HelloApplication.getCurrentThemePath());
    }
}