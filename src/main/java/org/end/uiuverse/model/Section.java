package org.end.uiuverse.model;

public class Section {
    private long id;
    private String name;
    private String description;
    private int topicCount;
    private int postCount;
    private String lastActivity;

    public Section(long id, String name, String description, int topicCount, int postCount, String lastActivity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.topicCount = topicCount;
        this.postCount = postCount;
        this.lastActivity = lastActivity;
    }

    // Getters
    public long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getTopicCount() { return topicCount; }
    public int getPostCount() { return postCount; }
    public String getLastActivity() { return lastActivity; }
}