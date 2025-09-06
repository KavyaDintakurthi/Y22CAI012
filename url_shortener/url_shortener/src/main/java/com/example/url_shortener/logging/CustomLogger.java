package com.example.url_shortener.logging;
import java.time.Instant;
public class CustomLogger {
    public static void log(String level, String message) {
        System.out.println("[" + level + "] " + Instant.now() + " -> " + message);
    }
}