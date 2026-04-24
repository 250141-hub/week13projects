package org.example;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CountdownTimer extends Application {

    private int remainingSeconds = 0;
    private Timeline timeline;

    @Override
    public void start(Stage stage) {

        TextField input = new TextField();
        input.setPromptText("Enter minutes");

        Label timeLabel = new Label("00:00");
        timeLabel.setStyle("-fx-font-size: 52; -fx-font-weight: bold;");

        Label status = new Label();

        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause / Resume");
        Button resetBtn = new Button("Reset");

        startBtn.setOnAction(e -> {
            try {
                int minutes = Integer.parseInt(input.getText().trim());
                if (minutes <= 0) throw new Exception();

                remainingSeconds = minutes * 60;
                status.setText("");

                timeline = new Timeline(new KeyFrame(Duration.seconds(1), ev -> {
                    remainingSeconds--;

                    int min = remainingSeconds / 60;
                    int sec = remainingSeconds % 60;
                    timeLabel.setText(String.format("%02d:%02d", min, sec));

                    if (remainingSeconds <= 0) {
                        timeline.stop();

                        FadeTransition ft = new FadeTransition(Duration.seconds(0.5), timeLabel);
                        ft.setFromValue(1.0);
                        ft.setToValue(0.1);
                        ft.setAutoReverse(true);
                        ft.setCycleCount(Animation.INDEFINITE);
                        ft.play();

                        timeLabel.setStyle("-fx-text-fill: red; -fx-font-size: 52;");
                    }
                }));

                timeline.setCycleCount(Animation.INDEFINITE);
                timeline.play();

            } catch (Exception ex) {
                status.setText("Invalid input!");
            }
        });

        pauseBtn.setOnAction(e -> {
            if (timeline == null) return;

            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();
            } else {
                timeline.play();
            }
        });

        resetBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            remainingSeconds = 0;
            timeLabel.setText("00:00");
            timeLabel.setStyle("-fx-font-size: 52;");
        });

        VBox root = new VBox(16, input, timeLabel, startBtn, pauseBtn, resetBtn, status);
        root.setPadding(new Insets(30));

        stage.setScene(new Scene(root, 340, 260));
        stage.setTitle("Countdown Timer");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}