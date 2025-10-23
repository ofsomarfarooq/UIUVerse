package org.end.uiuverse.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDao {
    public List<Message> getMessagesForChat(long chatId) throws SQLException {
        List<Message> messages = new ArrayList<>();
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT m.*, u.username FROM messages m JOIN users u ON m.sender_id = u.id WHERE chat_id = ? ORDER BY sent_at ASC";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setLong(1, chatId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        messages.add(new Message(
                                rs.getLong("id"),
                                rs.getLong("chat_id"),
                                rs.getLong("sender_id"),
                                rs.getString("username"),
                                rs.getString("content"),
                                rs.getTimestamp("sent_at").toString()
                        ));
                    }
                }
            }
        }
        return messages;
    }

    public void sendMessage(long chatId, long senderId, String content) throws SQLException {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO messages (chat_id, sender_id, content) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setLong(1, chatId);
                stmt.setLong(2, senderId);
                stmt.setString(3, content);
                stmt.executeUpdate();
            }
        }
    }

    // Message POJO
    public static class Message {
        private long id;
        private long chatId;
        private long senderId;
        private String senderUsername;
        private String content;
        private String sentAt;
        public Message(long id, long chatId, long senderId, String senderUsername, String content, String sentAt) {
            this.id = id; this.chatId = chatId; this.senderId = senderId;
            this.senderUsername = senderUsername; this.content = content; this.sentAt = sentAt;
        }
        public String getSenderUsername() { return senderUsername; }
        public String getContent() { return content; }
        public String getSentAt() { return sentAt; }
    }
}