package org.end.uiuverse.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class HomeController {
    @FXML
    private VBox newsfeedBox;

    @FXML
    public void initialize() {
        addNewsfeedPost("Jane Doe", "Just finished my AI project! #TechTalks", 12, 3, 1);
        addNewsfeedPost("UIU Admin", "Exam schedule published. Check Announcements.", 30, 1, 0);
        addNewsfeedPost("Alumni: John Smith", "We're hiring interns at Google! #Career", 22, 5, 4);
        // ... load from DB for real data
    }

    private void addNewsfeedPost(String author, String content, int likes, int comments, int shares) {
        VBox card = new VBox(5);
        card.getStyleClass().add("newsfeed-card");
        Label header = new Label(author);
        header.getStyleClass().add("newsfeed-header");
        Label body = new Label(content);
        body.getStyleClass().add("newsfeed-content");
        HBox actions = new HBox(10);
        actions.setAlignment(Pos.CENTER_LEFT);
        actions.getStyleClass().add("newsfeed-actions");
        Button likeBtn = new Button("👍 " + likes);
        Button commentBtn = new Button("💬 " + comments);
        Button shareBtn = new Button("🔁 " + shares);
        actions.getChildren().addAll(likeBtn, commentBtn, shareBtn);
        card.getChildren().addAll(header, body, actions);
        newsfeedBox.getChildren().add(card);
    }

    @FXML private void onViewProfile() { /* Go to profile view */ }
    @FXML private void onViewActivities() { /* Go to my activities view */ }




    @FXML private void goHome() { /* switch to dashboard */ }
    @FXML private void goForum() { switchScene("/org/end/uiuverse/Dashboard-view.fxml", "Home" ); }
    @FXML private void goInbox() { /* switch to inbox-view.fxml */ }
    @FXML private void goAnnouncements() { /* switch to announcements-view.fxml */ }
    @FXML private void goEvents() { /* switch to events-view.fxml */ }
    @FXML private void goCareer() { /* switch to career-corner-view.fxml */ }
    @FXML private void goAlumni() { /* switch to alumni-view.fxml */ }
    @FXML private void goActivities() { /* switch to activities-view.fxml */ }
    @FXML private void goFaculty() { /* switch to faculty-panel-view.fxml */ }
    @FXML private void goProfile() { /* switch to profile-view.fxml */ }
    @FXML private void goSettings() { /* switch to settings-view.fxml */ }
    @FXML private void goNotifications() { /* switch to notifications-view.fxml */ }
    @FXML private void onNewPost() { /* show new post dialog or switch scene */ }


    private void switchScene(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load(), 1920, 1000);
            Stage stage = (Stage) newsfeedBox.getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
