package com.example.kutira_kone.models;

public class User {
    private String id;
    private String name;
    private String shopName;
    private String village;
    private String email;
    private int scrapsListed;
    private int swapsCompleted;

    public User() {}

    // Getters and setters
    public String getId()               { return id; }
    public void setId(String id)        { this.id = id; }
    public String getName()             { return name; }
    public void setName(String v)       { this.name = v; }
    public String getShopName()         { return shopName; }
    public void setShopName(String v)   { this.shopName = v; }
    public String getVillage()          { return village; }
    public void setVillage(String v)    { this.village = v; }
    public String getEmail()            { return email; }
    public void setEmail(String v)      { this.email = v; }
    public int getScrapsListed()        { return scrapsListed; }
    public void setScrapsListed(int v)  { this.scrapsListed = v; }
    public int getSwapsCompleted()      { return swapsCompleted; }
    public void setSwapsCompleted(int v){ this.swapsCompleted = v; }
}