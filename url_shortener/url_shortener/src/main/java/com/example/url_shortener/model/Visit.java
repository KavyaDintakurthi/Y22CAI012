package com.example.url_shortener.model;
import java.time.Instant;
public class Visit {
    private Instant timestamp;
    private String referrer;
    private String location;

    public Visit(String referrer, String location) {
        this.timestamp = Instant.now();
        this.referrer = referrer == null ? "direct" : referrer;
        this.location = location == null ? "unknown" : location;
    }
    public Instant getTimestamp() { return timestamp; }
    public String getReferrer() { return referrer; }
    public String getLocation() { return location; }
}