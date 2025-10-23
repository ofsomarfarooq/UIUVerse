package org.end.uiuverse.db;

import org.end.uiuverse.model.Section;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SectionDao {
    public List<Section> findAll() {
        List<Section> sections = new ArrayList<>();
        String sql = "SELECT * FROM sections";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                sections.add(new Section(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getInt("topic_count"),
                        rs.getInt("post_count"),
                        String.valueOf(rs.getTimestamp("last_activity"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sections;
    }
}
