package com.aegiscare;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Main.java
 *
 * The entry point of the whole application. It launches JavaFX
 * and shows the Login screen first.
 */
public class Main extends Application {

    private static Scene mainScene;
    private static Stage mainStage;

    @Override
    public void start(Stage stage) throws IOException {
        mainStage = stage;
        stage.setTitle("AegisCare Emergency Medical Center");

        Parent root = loadFXML("login");
        mainScene = new Scene(root, 1000, 650);
        mainScene.getStylesheets().add(Main.class.getResource("/com/aegiscare/css/style.css").toExternalForm());

        stage.setScene(mainScene);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.show();
    }

    /**
     * Utility used by every controller to switch screens, e.g.
     * Main.switchScene("dashboard");
     */
    public static void switchScene(String fxmlName) {
        try {
            Parent root = loadFXML(fxmlName);
            mainScene.setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Stage getStage() {
        return mainStage;
    }

    private static Parent loadFXML(String fxmlName) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/com/aegiscare/fxml/" + fxmlName + ".fxml"));
        return loader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
