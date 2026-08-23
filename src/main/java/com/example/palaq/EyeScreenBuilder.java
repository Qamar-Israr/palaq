package com.example.palaq;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Screen;

public class EyeScreenBuilder {

    public static void build(Stage stage, Color irisColor, String position) {
        Ellipse ellipseOutline = new Ellipse();
        ellipseOutline.setRadiusX(45);
        ellipseOutline.setRadiusY(25);
        ellipseOutline.setFill(Color.WHITE);
        ellipseOutline.setStroke(Color.BLACK);

        Circle pupilOut = new Circle();
        pupilOut.setRadius(20);
        pupilOut.setFill(irisColor); // uses the color passed in from Screen 2

        Circle pupilIn = new Circle();
        pupilIn.setRadius(9);
        pupilIn.setFill(Color.BLACK);

        Circle sparkle1 = new Circle();
        sparkle1.setRadius(2.5);
        sparkle1.setFill(Color.WHITE);
        sparkle1.setTranslateX(-6);
        sparkle1.setTranslateY(-5);

        Circle sparkle2 = new Circle();
        sparkle2.setRadius(1.7);
        sparkle2.setFill(Color.WHITE);
        sparkle2.setTranslateX(4);
        sparkle2.setTranslateY(4);

        Group eyeGroup = new Group(ellipseOutline, pupilOut, pupilIn, sparkle1, sparkle2);
        eyeGroup.setTranslateX(46);
        eyeGroup.setTranslateY(30);

        Group root = new Group(eyeGroup);
        Scene scene = new Scene(root, 110, 60);
        scene.setFill(Color.TRANSPARENT);

        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setAlwaysOnTop(true);
        stage.setScene(scene);

        // Position based on Screen 2 selection
        double[] coords = getPositionCoords(position);
        stage.setX(coords[0]);
        stage.setY(coords[1]);

        stage.show();

        eyeController controller = new eyeController();
        controller.startBlinking(eyeGroup);
        controller.enableDrag(root, stage);

        RightClickMenu contextMenuController = new RightClickMenu(controller);
        contextMenuController.attachContextMenu(root, stage, eyeGroup, pupilOut);
    }

    private static double[] getPositionCoords(String position) {
        double screenWidth = Screen.getPrimary().getVisualBounds().getWidth();
        double screenHeight = Screen.getPrimary().getVisualBounds().getHeight();

        switch (position) {
            case "Top-Left": return new double[]{50, 50};
            case "Top-Right": return new double[]{screenWidth - 150, 50};
            case "Bottom-Left": return new double[]{50, screenHeight - 150};
            case "Bottom-Right":
            default: return new double[]{screenWidth - 150, screenHeight - 150};
        }
    }
}