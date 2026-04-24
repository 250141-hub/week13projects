package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;

public class ContactBook extends Application {

    private Stage stage;
    private ListView<String> listView = new ListView<>();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        showMainScene();
    }

    private void showMainScene() {
        Button addBtn = new Button("Add New");
        Button deleteBtn = new Button("Delete Selected");
        Button refreshBtn = new Button("Refresh");

        loadContacts();

        addBtn.setOnAction(e -> showAddScene());

        deleteBtn.setOnAction(e -> {
            int selectedIndex = listView.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                listView.getItems().remove(selectedIndex);
                saveAll();
            }
        });

        refreshBtn.setOnAction(e -> loadContacts());

        VBox root = new VBox(10, listView, addBtn, deleteBtn, refreshBtn);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 480, 380));
        stage.setTitle("Contact Book");
        stage.show();
    }

    private void showAddScene() {
        TextField nameField = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();

        Label status = new Label();

        Button saveBtn = new Button("Save");
        Button cancelBtn = new Button("Cancel");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Phone:"), 0, 1);
        grid.add(phoneField, 1, 1);

        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);

        saveBtn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                String phone = phoneField.getText().trim();
                String email = emailField.getText().trim();

                if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                    status.setText("Fill all fields!");
                    return;
                }

                BufferedWriter bw = new BufferedWriter(
                        new FileWriter("contacts.txt", true)
                );
                bw.write(name + "|" + phone + "|" + email);
                bw.newLine();
                bw.close();

                showMainScene();

            } catch (Exception ex) {
                status.setText("Error saving!");
            }
        });

        cancelBtn.setOnAction(e -> showMainScene());

        VBox root = new VBox(10, grid, saveBtn, cancelBtn, status);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 480, 380));
    }

    private void loadContacts() {
        listView.getItems().clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                listView.getItems().add(p[0] + " --- " + p[1] + "@" + p[2]);
            }
            br.close();
        } catch (Exception e) {
            // ignore
        }
    }

    private void saveAll() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"));
            for (String item : listView.getItems()) {
                String[] parts = item.split(" --- |@");
                bw.write(parts[0] + "|" + parts[1] + "|" + parts[2]);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}