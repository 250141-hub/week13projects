package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;

public class ExpenseTracker extends Application {

    @Override
    public void start(Stage stage) {

        TextField categoryField = new TextField();
        TextField amountField = new TextField();
        TextField noteField = new TextField();

        Label status = new Label();
        TextArea summaryArea = new TextArea();
        summaryArea.setEditable(false);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Category:"), 0, 0);
        grid.add(categoryField, 1, 0);

        grid.add(new Label("Amount:"), 0, 1);
        grid.add(amountField, 1, 1);

        grid.add(new Label("Note:"), 0, 2);
        grid.add(noteField, 1, 2);

        Button addBtn = new Button("Add Expense");
        Button showBtn = new Button("Show Summary");
        Button clearBtn = new Button("Clear Fields");

        addBtn.setOnAction(e -> {
            try {
                String category = categoryField.getText().trim();
                String amountText = amountField.getText().trim();
                String note = noteField.getText().trim();

                if (category.isEmpty() || amountText.isEmpty()) {
                    status.setText("Error: Required fields!");
                    status.setStyle("-fx-text-fill: red;");
                    return;
                }

                double amount = Double.parseDouble(amountText);

                BufferedWriter bw = new BufferedWriter(
                        new FileWriter("expenses.txt", true)
                );
                bw.write(category + "|" + amount + "|" + note);
                bw.newLine();
                bw.close();

                status.setText("Saved!");
                status.setStyle("-fx-text-fill: green;");

            } catch (Exception ex) {
                status.setText("Invalid input!");
                status.setStyle("-fx-text-fill: red;");
            }
        });

        showBtn.setOnAction(e -> {
            summaryArea.clear();
            double total = 0;

            try {
                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                String line;

                while ((line = br.readLine()) != null) {
                    String[] p = line.split("\\|");
                    String cat = p[0];
                    double amt = Double.parseDouble(p[1]);
                    String note = p[2];

                    total += amt;
                    summaryArea.appendText(cat + " --- $" + amt + " (" + note + ")\n");
                }

                summaryArea.appendText("Total: $" + total);
                br.close();

            } catch (Exception ex) {
                summaryArea.setText("No data found.");
            }
        });

        clearBtn.setOnAction(e -> {
            categoryField.clear();
            amountField.clear();
            noteField.clear();
            status.setText("");
        });

        VBox root = new VBox(12, grid, addBtn, showBtn, clearBtn, status, summaryArea);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 460, 420));
        stage.setTitle("Expense Tracker");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
