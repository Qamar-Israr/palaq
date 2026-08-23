package com.example.palaq;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.scene.Group;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RightClickMenu {

    private boolean isPaused = false;
    private eyeController eyeController;

    public RightClickMenu(eyeController eyeController) {
        this.eyeController = eyeController;
    }

    public void attachContextMenu(Group root, Stage stage, Group eyeGroup, Circle iris) {
        ContextMenu menu = new ContextMenu();

        // --- Iris Color ---
        Color currentColor = (Color) iris.getFill();
        ColorPicker picker = new ColorPicker(currentColor);
        picker.setOnAction(ev -> {
            Color chosen = picker.getValue();
            if (isTooDark(chosen)) {
                picker.setValue(currentColor);
                iris.setFill(currentColor);
            } else {
                iris.setFill(chosen);
            }
        });

        HBox colorRow = new HBox(8, new Label("Change Iris Color:"), picker);
        colorRow.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        CustomMenuItem colorItem = new CustomMenuItem(colorRow);
        colorItem.setHideOnClick(false);


        // --- Opacity Slider ---

        Slider opacitySlider = new Slider(0.2, 1.0, stage.getOpacity());
        opacitySlider.valueProperty().addListener((obs, oldVal, newVal) ->
                stage.setOpacity(newVal.doubleValue())
        );
        opacitySlider.setPrefWidth(100);

        HBox opacityRow = new HBox(8, new Label("Change Opacity:"), opacitySlider);
        opacityRow.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        CustomMenuItem opacityItem = new CustomMenuItem(opacityRow);
        opacityItem.setHideOnClick(false);

        // --- Position submenu ---
        Menu positionMenu = new Menu("Position");
        MenuItem topLeft = new MenuItem("Top-Left");
        MenuItem topRight = new MenuItem("Top-Right");
        MenuItem bottomLeft = new MenuItem("Bottom-Left");
        MenuItem bottomRight = new MenuItem("Bottom-Right");

        topLeft.setOnAction(e -> moveTo(stage, 50, 50));
        topRight.setOnAction(e -> moveTo(stage, getScreenWidth() - 150, 50));
        bottomLeft.setOnAction(e -> moveTo(stage, 50, getScreenHeight() - 150));
        bottomRight.setOnAction(e -> moveTo(stage, getScreenWidth() - 150, getScreenHeight() - 150));

        positionMenu.getItems().addAll(topLeft, topRight, bottomLeft, bottomRight);

        // --- Pause/Resume ---
        MenuItem pauseResumeItem = new MenuItem("Pause");
        pauseResumeItem.setOnAction(e -> {
            isPaused = !isPaused;
            if (isPaused) {
                eyeController.pauseBlinking();
                pauseResumeItem.setText("Resume");
            } else {
                eyeController.resumeBlinking(eyeGroup);
                pauseResumeItem.setText("Pause");
            }
        });

        // --- Exit ---
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setStyle("-fx-text-fill: red;");
        exitItem.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Exit Palaq");
            confirm.setHeaderText(null);
            confirm.setContentText("Are you sure you want to close Palaq?");

            ButtonType yesButton = new ButtonType("Yes, Exit");
            ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            confirm.getButtonTypes().setAll(yesButton, cancelButton);

            confirm.showAndWait().ifPresent(response -> {
                if (response == yesButton) {
                    stage.close();
                }
            });
        });

        menu.getItems().addAll(
                colorItem,
                opacityItem,
                positionMenu,
                new SeparatorMenuItem(),
                pauseResumeItem,
                new SeparatorMenuItem(),
                exitItem
        );

        root.setOnContextMenuRequested(event ->
                menu.show(root, event.getScreenX(), event.getScreenY())
        );
    }

    private void moveTo(Stage stage, double targetX, double targetY) {
        stage.setX(targetX);
        stage.setY(targetY);
    }

    private double getScreenWidth() {
        return Screen.getPrimary().getVisualBounds().getWidth();
    }

    private double getScreenHeight() {
        return Screen.getPrimary().getVisualBounds().getHeight();
    }

    private boolean isTooDark(Color color) {
        double brightness = 0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue();
        return brightness < 0.15;
    }

}
