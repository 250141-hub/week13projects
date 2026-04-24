package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.util.*;

public class FlashcardApp extends Application {

    private ArrayList<String[]> cards = new ArrayList<>();
    private int index = 0;
    private boolean showingQuestion = true;

    @Override
    public void start(Stage stage) {

        Label counter = new Label();
        Label cardLabel = new Label();
        cardLabel.setWrapText(true);
        cardLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-background-color: lightblue;");
        cardLabel.setMaxWidth(400);

        Button flipBtn = new Button("Flip");
        Button nextBtn = new Button("Next");
        Button prevBtn = new Button("Previous");

        loadCards();

        if (cards.isEmpty()) {
            cardLabel.setText("No cards found. Add cards to cards.txt");
        } else {
            updateCard(counter, cardLabel);
        }

        flipBtn.setOnAction(e -> {
            if (cards.isEmpty()) return;

            if (showingQuestion) {
                cardLabel.setText(cards.get(index)[1]);
                cardLabel.setStyle("-fx-background-color: lightgreen;");
            } else {
                cardLabel.setText(cards.get(index)[0]);
                cardLabel.setStyle("-fx-background-color: lightblue;");
            }
            showingQuestion = !showingQuestion;
        });

        nextBtn.setOnAction(e -> {
            if (cards.isEmpty()) return;
            index = (index + 1) % cards.size();
            showingQuestion = true;
            updateCard(counter, cardLabel);
        });

        prevBtn.setOnAction(e -> {
            if (cards.isEmpty()) return;
            index = (index - 1 + cards.size()) % cards.size();
            showingQuestion = true;
            updateCard(counter, cardLabel);
        });

        VBox root = new VBox(16, counter, cardLabel, flipBtn, nextBtn, prevBtn);
        root.setPadding(new Insets(30));

        stage.setScene(new Scene(root, 480, 300));
        stage.setTitle("Flashcard App");
        stage.show();
    }

    private void loadCards() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("src/main/cards.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                cards.add(line.split("\\|"));
            }
            br.close();
        } catch (Exception e) {
            // ignore
        }
    }

    private void updateCard(Label counter, Label cardLabel) {
        counter.setText("Card " + (index + 1) + " / " + cards.size());
        cardLabel.setText(cards.get(index)[0]);
        cardLabel.setStyle("-fx-background-color: lightblue;");
    }

    public static void main(String[] args) {
        launch();
    }
}