package com.example.test_student_management.model;

public class Npc {
    private int id;
    private int campaignId;
    private String name;
    private String affiliation;
    private String backstory;

    public Npc() {}

    public Npc(int id, int campaignId, String name, String affiliation, String backstory) {
        this.id = id;
        this.campaignId = campaignId;
        this.name = name;
        this.affiliation = affiliation;
        this.backstory = backstory;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCampaignId() { return campaignId; }
    public void setCampaignId(int campaignId) { this.campaignId = campaignId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAffiliation() { return affiliation; }
    public void setAffiliation(String affiliation) { this.affiliation = affiliation; }
    public String getBackstory() { return backstory; }
    public void setBackstory(String backstory) { this.backstory = backstory; }
}