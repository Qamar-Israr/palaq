package com.example.palaq;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.stage.Stage;
import javafx.util.Duration;

public class eyeController {
    private double setX = 0;
    private double setY = 0;
    private Timeline currentBlink;
    private PauseTransition currentPause;

    public void startBlinking(Group eyeGroup) {
        currentBlink = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(eyeGroup.scaleYProperty(), 1)),
                new KeyFrame(Duration.millis(100), new KeyValue(eyeGroup.scaleYProperty(), 0.05)),
                new KeyFrame(Duration.millis(200), new KeyValue(eyeGroup.scaleYProperty(), 1))
        );


        currentBlink.setOnFinished(e -> scheduleNextBlink(eyeGroup));
        currentBlink.play();
    }

    private void scheduleNextBlink(Group eyeGroup) {
        double randomDelay = 2 + Math.random() * 4;
        currentPause = new PauseTransition(Duration.seconds(randomDelay));
        currentPause.setOnFinished(e -> startBlinking(eyeGroup));
        currentPause.play();
    }

    public void enableDrag(Group root, Stage stage) {
        root.setOnMousePressed(event -> {
            setX = event.getSceneX();
            setY = event.getSceneY();
        });

        root.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - setX);
            stage.setY(event.getScreenY() - setY);
        });
    }



    public void pauseBlinking() {
        if (currentBlink != null) currentBlink.stop();
        if (currentPause != null) currentPause.stop();

    }

    public void resumeBlinking(Group eyeGroup) {
        startBlinking(eyeGroup);
    }
}
