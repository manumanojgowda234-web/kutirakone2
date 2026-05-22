package com.example.kutira_kone.models;

public class FabricScrap {

    private String id;
    private String userId;
    private String ownerId;

    private String shopName;
    private String ownerName;
    private String village;

    private String materialType;
    private String color;
    private double size;
    private String description;

    private String imageUrl;
    private String listingType;

    private double price;
    private double latitude;
    private double longitude;

    private boolean available = true;

    public FabricScrap() {
    }

    public FabricScrap(String userId,
                       String shopName,
                       String ownerName,
                       String village,
                       String materialType,
                       String color,
                       double size,
                       String description,
                       String imageUrl,
                       String listingType,
                       double price,
                       double latitude,
                       double longitude) {

        this.userId = userId;
        this.ownerId = userId;

        this.shopName = shopName;
        this.ownerName = ownerName;
        this.village = village;

        this.materialType = materialType;
        this.color = color;
        this.size = size;
        this.description = description;

        this.imageUrl = imageUrl;
        this.listingType = listingType;

        this.price = price;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // GETTERS

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getShopName() {
        return shopName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVillage() {
        return village;
    }

    public String getMaterialType() {
        return materialType;
    }

    public String getColor() {
        return color;
    }

    public double getSize() {
        return size;
    }

    public double getSizeMeters() {
        return size;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getListingType() {
        return listingType;
    }

    public double getPrice() {
        return price;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isAvailable() {
        return available;
    }

    // SETTERS

    public void setId(String id) {
        this.id = id;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}