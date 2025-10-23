package org.end.uiuverse.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.scene.Node;
import org.end.uiuverse.chat.ChatClient;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class InboxController {
    @FXML private ListView<HBox> chatListView; // Each contact row is an HBox with avatar+name
    @FXML private VBox messageBox;
    @FXML private TextField messageField;
    @FXML private Label chatName;
    @FXML private Label chatStatus;
    @FXML private ImageView chatAvatar;
    @FXML private ScrollPane chatScrollPane;

    private ChatClient chatClient;
    private String currentUsername = "jane"; // Set from login/session
    private String chattingWith = "ahmed";   // Set when selecting contact

    // Map contact name to avatar path (demo)
    private Map<String, String> contactAvatars = new HashMap<>() {{
        put("Jane Doe", "/org/end/uiuverse/assets/jane.png");
        put("UIU Alumni Club", "/org/end/uiuverse/assets/alumni.png");
        put("Faculty: Dr. Ahmed", "/org/end/uiuverse/assets/ahmed.png");
    }};

    @FXML
    public void initialize() {
        // Populate contacts list (as HBox: avatar + name)
        for (String name : contactAvatars.keySet()) {
            HBox row = createContactRow(name, contactAvatars.get(name));
            chatListView.getItems().add(row);
        }
        chatListView.getSelectionModel().select(0); // Default select first chat
        updateChatHeader("Jane Doe", contactAvatars.get("Jane Doe"));

        chatListView.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                String name = ((Label)selected.getChildren().get(1)).getText();
                updateChatHeader(name, contactAvatars.getOrDefault(name, "/org/end/uiuverse/assets/default-avatar.png"));
                chattingWith = name.equals("Jane Doe") ? "ahmed" : "jane"; // Demo: invert for two users
                messageBox.getChildren().clear();
                // TODO: Load chat history from DB for this contact
            }
        });

        try {
            chatClient = new ChatClient();
            chatClient.connect("localhost", 5000);
            chatClient.listen(msg -> Platform.runLater(() -> handleIncomingMessage(msg)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private HBox createContactRow(String name, String avatarUrl) {
        ImageView avatar;
        URL url = getClass().getResource(avatarUrl);
        if (url != null) {
            avatar = new ImageView(new Image(url.toExternalForm(), 36, 36, true, true));
        } else {
            URL defUrl = getClass().getResource("/org/end/uiuverse/assets/default-avatar.png");
            avatar = new ImageView(new Image(defUrl.toExternalForm(), 36, 36, true, true));
        }
        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: 600; -fx-padding: 0 0 0 12;");
        HBox row = new HBox(avatar, nameLabel);
        row.setSpacing(8);
        row.setStyle("-fx-padding: 8 0 8 16;");
        return row;
    }

    private void updateChatHeader(String name, String avatarUrl) {
        chatName.setText(name);
        chatStatus.setText("online");
        URL url = getClass().getResource(avatarUrl);
        if (url != null) {
            chatAvatar.setImage(new Image(url.toExternalForm(), 40, 40, true, true));
        } else {
            URL defUrl = getClass().getResource("/org/end/uiuverse/assets/default-avatar.png");
            chatAvatar.setImage(new Image(defUrl.toExternalForm(), 40, 40, true, true));
        }
    }

    @FXML
    private void onSendMessage() {
        String msg = messageField.getText().trim();
        if (!msg.isEmpty()) {
            String displayMsg = currentUsername + ":" + msg;
            chatClient.send(displayMsg); // Live send
            addMessageBubble(currentUsername, msg, true, System.currentTimeMillis());
            messageField.clear();
            // TODO: save to DB for chat history
        }
    }

    private void handleIncomingMessage(String rawMsg) {
        // Format: sender:message
        String[] parts = rawMsg.split(":", 2);
        if (parts.length == 2) {
            String sender = parts[0];
            String msg = parts[1];
            boolean sent = sender.equals(currentUsername);
            addMessageBubble(sender, msg, sent, System.currentTimeMillis());
        }
    }

    private void addMessageBubble(String sender, String msg, boolean sent, long timestamp) {
        VBox bubble = new VBox(2);
        bubble.getStyleClass().addAll("message-bubble", sent ? "sent" : "received");
        Label msgLabel = new Label(msg);
        msgLabel.setWrapText(true);

        Label timeLabel = new Label(formatTimestamp(timestamp));
        timeLabel.getStyleClass().add("message-timestamp");
        bubble.getChildren().addAll(msgLabel, timeLabel);

        HBox row = new HBox();
        if (sent) {
            row.getChildren().addAll(new Pane(), bubble); // right side
        } else {
            row.getChildren().addAll(bubble, new Pane()); // left side
        }
        HBox.setHgrow(row.getChildren().get(0), Priority.ALWAYS);
        HBox.setHgrow(row.getChildren().get(1), Priority.ALWAYS);

        messageBox.getChildren().add(row);
        Platform.runLater(() -> chatScrollPane.setVvalue(1.0)); // Scroll to bottom
    }

    private String formatTimestamp(long millis) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm");
        return sdf.format(new java.util.Date(millis));
    }
}