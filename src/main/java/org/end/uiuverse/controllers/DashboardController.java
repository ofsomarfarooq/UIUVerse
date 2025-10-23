package org.end.uiuverse.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class DashboardController {
    @FXML
    private FlowPane cardsFlow;

    @FXML
    public void initialize() {
        // Add feature cards (these are just examples, you can load from DB or config)
        addFeatureCard("Forum", "Join discussions, ask questions, share answers.", "Go to Forum", Color.DODGERBLUE);
        addFeatureCard("Inbox", "Private messages with students, faculty, alumni.", "Check your Inbox", Color.LIGHTGREEN);
        addFeatureCard("Announcements", "University news and official updates.", "View Announcements", Color.ORANGE);
        addFeatureCard("Events", "Upcoming university events and activities.", "View Events", Color.HOTPINK);
        addFeatureCard("Career Corner", "Jobs and internships for students and alumni.", "See Opportunities", Color.GOLDENROD);
        addFeatureCard("Alumni Network", "Connect with alumni, request mentorship.", "See Alumni", Color.DARKCYAN);
        addFeatureCard("My Activities", "Your posts, replies, and contributions.", "View My Activities", Color.ROYALBLUE);
        addFeatureCard("Faculty Panel", "Faculty/admin tools for managing content.", "Go to Faculty Panel", Color.CRIMSON);
    }

    private void addFeatureCard(String title, String desc, String buttonText, Color avatarColor) {
        VBox card = new VBox(8);
        card.getStyleClass().add("dashboard-card");
        card.setAlignment(Pos.TOP_LEFT);

        Circle avatar = new Circle(24, avatarColor);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("card-title");
        Label descLabel = new Label(desc);
        descLabel.getStyleClass().add("card-desc");

        card.getChildren().addAll(avatar, titleLabel, descLabel);

        // Make card clickable
        card.setOnMouseClicked(e -> handleCardClick(title));

        cardsFlow.getChildren().add(card);
    }

    private void handleCardClick(String feature) {
        switch (feature) {
            case "Forum":
                goForum();
                break;
            case "Inbox":
                goInbox();
                break;
            case "Announcements":
                goAnnouncements();
                break;
            case "Events":
                goEvents();
                break;
            case "Career Corner":
                goCareer();
                break;
            case "Alumni Network":
                goAlumni();
                break;
            case "My Activities":
                goActivities();
                break;
            case "Faculty Panel":
                goFaculty();
                break;
        }
    }

    // Navigation sidebar handlers (connect these to your scene navigation logic)
    @FXML private void goHome() { switchScene("/org/end/uiuverse/home-view.fxml", "Home");}
    @FXML private void goForum() { /* switch to forum-view.fxml */ }
    @FXML private void goInbox() { switchScene("/org/end/uiuverse/inbox-view.fxml", "Inbox");}
    @FXML private void goAnnouncements() { /* switch to announcements-view.fxml */ }
    @FXML private void goEvents() { /* switch to events-view.fxml */ }
    @FXML private void goCareer() { /* switch to career-corner-view.fxml */ }
    @FXML private void goAlumni() { /* switch to alumni-view.fxml */ }
    @FXML private void goActivities() { /* switch to activities-view.fxml */ }
    @FXML private void goFaculty() { /* switch to faculty-panel-view.fxml */ }
    @FXML private void goProfile() { /* switch to profile-view.fxml */ }
    @FXML private void goSettings() { /* switch to settings-view.fxml */ }
    @FXML private void goNotifications() { /* switch to notifications-view.fxml */ }
    @FXML private void onNewPost() {  }



    private void switchScene(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load(), 1920, 1000);
            Stage stage = (Stage) cardsFlow.getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}