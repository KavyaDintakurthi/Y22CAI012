package com.example.url_shortener.controller;

import com.example.url_shortener.model.ShortUrl;
import com.example.url_shortener.service.UrlShortenerService;
import com.example.url_shortener.logging.CustomLogger;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
public class UrlShortenerController {

    private final UrlShortenerService service;

    public UrlShortenerController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/shorturls")
    public ResponseEntity<?> createShortUrl(@RequestBody Map<String,Object> body, HttpServletRequest req){
        try {
            String url = (String) body.get("url");
            Integer validity = (body.get("validity") instanceof Number) ? ((Number) body.get("validity")).intValue() : null;
            String shortcode = (String) body.get("shortcode");

            if (url == null || url.isBlank()) {
                return ResponseEntity.badRequest().body(Map.of("error", "URL must be provided"));
            }

            ShortUrl mapping = service.createShortUrl(url, validity, shortcode);
            String host = req.getServerName() + ":" + req.getServerPort();

            Map<String, Object> resp = new HashMap<>();
            resp.put("shortLink", "http://" + host + "/" + mapping.getShortcode());
            resp.put("expiry", mapping.getExpiry());

            return ResponseEntity.status(201).body(resp);
        } catch (IllegalArgumentException e) {
            CustomLogger.log("ERROR", "Creation failed: " + e.getMessage());
            return ResponseEntity.status(409).body(Map.of("error", e.getMessage()));
        } catch (Exception ex) {
            CustomLogger.log("ERROR", "Unexpected error: " + ex.getMessage());
            return ResponseEntity.status(500).body(Map.of("error", "Server error"));
        }
    }

    @GetMapping("/{shortcode}")
    public ResponseEntity<?> redirect(@PathVariable String shortcode, HttpServletRequest req) {

        Optional<ShortUrl> mappingOpt = service.getValidMapping(shortcode);
        if (mappingOpt.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Shortcode not found or expired"));
        }

        ShortUrl mapping = mappingOpt.get();
        String referrer = req.getHeader("Referer");
        String location = "unknown";  // Placeholder for geo IP lookup

        service.recordClick(shortcode, referrer, location);
        return ResponseEntity.status(302).location(URI.create(mapping.getUrl())).build();
    }

    @GetMapping("/shorturls/{shortcode}")
    public ResponseEntity<?> stats(@PathVariable String shortcode) {

        Optional<ShortUrl> mappingOpt = service.getValidMapping(shortcode);
        if (mappingOpt.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Shortcode not found or expired"));
        }

        ShortUrl mapping = mappingOpt.get();
        Map<String,Object> result = new HashMap<>();
        result.put("shortcode", mapping.getShortcode());
        result.put("url", mapping.getUrl());
        result.put("createdAt", mapping.getCreatedAt());
        result.put("expiry", mapping.getExpiry());
        result.put("totalClicks", mapping.getClicks().size());
        result.put("clicks", mapping.getClicks());

        return ResponseEntity.ok(result);
    }
}