package com.example.palaq;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class SetupController {

    @FXML
    private ColorPicker irisColorPicker;

    @FXML
    private Label colorWarningLabel;

    @FXML
    private ChoiceBox<String> positionChoiceBox;

    @FXML
    private Circle previewIris;

    @FXML
    private Button skipButton;

    @FXML
    private Button nextButton;

    @FXML
    private Button previousButton;

    private String selectedPosition = "Bottom-Right";
    private Color selectedIrisColor = Color.RED;

    @FXML
    public void initialize() {

        positionChoiceBox.getItems().addAll("Top-Left", "Top-Right", "Bottom-Left", "Bottom-Right");
        positionChoiceBox.setValue("Bottom-Right");

        positionChoiceBox.setOnAction(e -> {
            selectedPosition = positionChoiceBox.getValue();
        });


        previewIris.setFill(selectedIrisColor);
        irisColorPicker.setValue(selectedIrisColor);


    }

    @FXML
    private void handleColorChange() {
        Color chosen = irisColorPicker.getValue();
        if (isTooDark(chosen)) {
            irisColorPicker.setValue(selectedIrisColor);
            colorWarningLabel.setVisible(true);

            javafx.animation.PauseTransition hide =
                    new javafx.animation.PauseTransition(javafx.util.Duration.seconds(3));
            hide.setOnFinished(ev -> colorWarningLabel.setVisible(false));
            hide.play();
        } else {
            selectedIrisColor = chosen;
            previewIris.setFill(chosen);
            colorWarningLabel.setVisible(false);
        }
    }

    private boolean isTooDark(Color color) {
        double brightness = 0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue();
        return brightness < 0.15;
    }

    @FXML
    private void handleSkip() {
        selectedIrisColor = Color.RED; // your chosen default
        selectedPosition = "Bottom-Right";
        goToEyeScreen();
    }

    @FXML
    private void handleNext() {
        goToEyeScreen();
    }

    @FXML
    private void handlePrevious() {
        try {
            HelloApplication.loadWelcomeScreen();
        } catch (java.io.IOException ex) {
            ex.printStackTrace();
        }
    }

    private void goToEyeScreen() {
        Stage stage = (Stage) nextButton.getScene().getWindow();
        stage.close();
        HelloApplication.loadEyeScreen(selectedIrisColor, selectedPosition);
    }
}