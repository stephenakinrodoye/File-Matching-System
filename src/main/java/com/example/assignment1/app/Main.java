package com.example.assignment1.app;

import com.example.assignment1.io.FileMatchMultiple;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main extends Application {
    private static final Path NEW_MAST = Paths.get("data/newmast.txt");

    @Override
    public void start(Stage stage) {
        TextArea area = new TextArea();
        area.setEditable(false);

        Button run = new Button("Run Multi-Transaction Match (Q2)");
        run.setOnAction(e -> {
            try {
                FileMatchMultiple.main(new String[]{});
                if (Files.exists(NEW_MAST)) {
                    area.setText(Files.readString(NEW_MAST));
                } else {
                    area.setText("No output file found.");
                }
            } catch (Exception ex) {
                area.setText("Error: " + ex.getMessage());
            }
        });

        VBox root = new VBox(10, run, area);
        Scene scene = new Scene(root, 640, 480);
        stage.setTitle("AOOJPV Assignment 1 — Viewer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}

