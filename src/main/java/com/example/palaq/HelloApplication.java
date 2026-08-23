package com.example.palaq;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        stage.setTitle("Palaq");
        loadWelcomeScreen();
    }

    public static void loadWelcomeScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("welcome.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getCurrentThemePath());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void loadSetupScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("setup.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getCurrentThemePath());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void loadEyeScreen(javafx.scene.paint.Color irisColor, String position) {
        Stage eyeStage = new Stage(); // new stage, not primaryStage
        EyeScreenBuilder.build(eyeStage, irisColor, position);
    }

    private static boolean isDarkMode = false;

    public static boolean isDarkMode() {
        return isDarkMode;
    }

    public static void setDarkMode(boolean darkMode) {
        isDarkMode = darkMode;
    }

    public static String getCurrentThemePath() {
        return isDarkMode
                ? HelloApplication.class.getResource("dark-theme.css").toExternalForm()
                : HelloApplication.class.getResource("light-theme.css").toExternalForm();
    }

    public static void main(String[] args) {
        launch(args);
    }

}