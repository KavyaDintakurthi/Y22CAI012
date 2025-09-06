package com.example.url_shortener.service;

//public class UrlService {
//}
import com.example.url_shortener.model.ShortUrl;
import com.example.url_shortener.model.Visit;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class UrlShortenerService {

    private final Map<String, ShortUrl> store = new ConcurrentHashMap<>();

    public ShortUrl createShortUrl(String url, Integer validity, String requestedCode) {
        int minutes = (validity == null ? 30 : validity);
        Instant expiry = Instant.now().plusSeconds(minutes * 60);

        String shortcode = requestedCode != null ? requestedCode : generateCode();
        if (store.containsKey(shortcode)) {
            throw new IllegalArgumentException("Shortcode already exists");
        }

        ShortUrl shortUrl = new ShortUrl(url, shortcode, expiry);
        store.put(shortcode, shortUrl);
        return shortUrl;
    }

    public ShortUrl findValid(String shortcode) {
        ShortUrl su = store.get(shortcode);
        if (su == null) return null;
        if (Instant.now().isAfter(su.getExpiry())) return null;
        return su;
    }

    public ShortUrl getStats(String shortcode) {
        return store.get(shortcode);
    }

    public void recordClick(String shortcode, String ref, String loc) {
        ShortUrl su = store.get(shortcode);
        if (su != null) su.addVisit(new Visit(ref, loc));
    }

    private String generateCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int idx = ThreadLocalRandom.current().nextInt(chars.length());
            sb.append(chars.charAt(idx));
        }
        return sb.toString();
    }


}