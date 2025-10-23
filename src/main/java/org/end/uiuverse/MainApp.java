package org.end.uiuverse;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/end/uiuverse/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 1920, 1000);

        primaryStage.setTitle("UIUVerse - Login");
        primaryStage.setScene(scene);
        primaryStage.show();

        primaryStage.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}