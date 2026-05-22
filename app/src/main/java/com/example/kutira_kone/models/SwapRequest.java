package com.example.kutira_kone.models;

public class SwapRequest {

    private String id;

    private String requesterId;
    private String requesterName;

    private String scrapId;
    private String scrapOwnerId;

    private String offerDescription;

    private String status;

    private long timestamp;

    public SwapRequest() {
    }

    // GETTERS

    public String getId() {
        return id;
    }

    public String getRequesterId() {
        return requesterId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getScrapId() {
        return scrapId;
    }

    public String getScrapOwnerId() {
        return scrapOwnerId;
    }

    public String getOfferDescription() {
        return offerDescription;
    }

    public String getStatus() {
        return status;
    }

    public long getTimestamp() {
        return timestamp;
    }

    // SETTERS

    public void setId(String id) {
        this.id = id;
    }

    public void setRequesterId(String requesterId) {
        this.requesterId = requesterId;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public void setScrapId(String scrapId) {
        this.scrapId = scrapId;
    }

    public void setScrapOwnerId(String scrapOwnerId) {
        this.scrapOwnerId = scrapOwnerId;
    }

    public void setOfferDescription(String offerDescription) {
        this.offerDescription = offerDescription;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}