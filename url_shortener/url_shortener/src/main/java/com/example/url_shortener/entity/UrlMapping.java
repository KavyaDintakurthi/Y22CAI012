package com.example.url_shortener.entity;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "url_mappings")
public class UrlMapping {
    @Id
    @Column(length = 20, unique = true)
    private String shortcode;
    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;
    @Column(name = "expiry_time", nullable = false)
    private Instant expiryTime;
    @Column(name = "created_time", nullable = false)
    private Instant createdTime;
    @OneToMany(mappedBy = "urlMapping", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ClickEvent> clickEvents = new ArrayList<>();
}