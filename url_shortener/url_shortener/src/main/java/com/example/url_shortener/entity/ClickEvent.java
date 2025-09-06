package com.example.url_shortener.entity;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "click_events")
public class ClickEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "click_time", nullable = false)
    private Instant clickTime;

    @Column(length = 512)
    private String referrer;

    @Column(length = 64)
    private String location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "url_mapping_shortcode", nullable = false)
    private UrlMapping urlMapping;

    public ClickEvent() {}

    public ClickEvent(Instant clickTime, String referrer, String location, UrlMapping urlMapping) {
        this.clickTime = clickTime;
        this.referrer = referrer;
        this.location = location;
        this.urlMapping = urlMapping;
    }

    // Getters and setters omitted for brevity

    public Long getId() {
        return id;
    }

    public Instant getClickTime() {
        return clickTime;
    }

    public String getReferrer() {
        return referrer;
    }

    public String getLocation() {
        return location;
    }

    public UrlMapping getUrlMapping() {
        return urlMapping;
    }
}
