package org.end.uiuverse.db;

public class TestConnection {
    public static void main(String[] args) {
        try (var conn = Database.getConnection()) {
            System.out.println("SUCCESS: Connected to DB!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}