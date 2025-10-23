package org.end.uiuverse.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChatDao {
    public List<Long> getUserChatIds(long userId) throws SQLException {
        List<Long> chatIds = new ArrayList<>();
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT chat_id FROM chat_members WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setLong(1, userId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        chatIds.add(rs.getLong("chat_id"));
                    }
                }
            }
        }
        return chatIds;
    }

    public List<String> getChatNames(List<Long> chatIds) throws SQLException {
        List<String> names = new ArrayList<>();
        if (chatIds.isEmpty()) return names;
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT id, chat_name FROM chats WHERE id IN (" + chatIds.stream().map(String::valueOf).reduce((a,b)->a+","+b).orElse("") + ")";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        names.add(rs.getString("chat_name"));
                    }
                }
            }
        }
        return names;
    }
}