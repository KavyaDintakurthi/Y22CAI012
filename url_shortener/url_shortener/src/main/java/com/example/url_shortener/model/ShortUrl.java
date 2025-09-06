package com.example.url_shortener.model;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
public class ShortUrl {
    private String originalUrl;
    private String shortcode;
    private Instant createdAt;
    private Instant expiry;
    private List<Visit> visits = new ArrayList<>();

    public ShortUrl(String originalUrl, String shortcode, Instant expiry) {
        this.originalUrl = originalUrl;
        this.shortcode = shortcode;
        this.createdAt = Instant.now();
        this.expiry = expiry;
    }
    public String getOriginalUrl() { return originalUrl; }
    public String getShortcode() { return shortcode; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getExpiry() { return expiry; }
    public List<Visit> getVisits() { return visits; }

    public void addVisit(Visit visit) {
        visits.add(visit);
    }
}
