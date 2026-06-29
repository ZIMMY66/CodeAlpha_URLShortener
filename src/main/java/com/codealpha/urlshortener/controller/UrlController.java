package com.codealpha.urlshortener.controller;

import com.codealpha.urlshortener.model.Url;
import com.codealpha.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class UrlController {

    @Autowired
    private UrlService urlService;

    // ✅ POST /shorten — Create a short URL
    // Body: { "url": "https://www.example.com/very/long/url" }
    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, String> body) {
        String originalUrl = body.get("url");

        if (originalUrl == null || originalUrl.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "URL cannot be empty"));
        }

        String shortUrl = urlService.createShortUrl(originalUrl);

        Map<String, String> response = new HashMap<>();
        response.put("originalUrl", originalUrl);
        response.put("shortUrl", shortUrl);
        response.put("message", "Short URL created successfully!");

        return ResponseEntity.ok(response);
    }

    // ✅ GET /s/{shortCode} — Redirect to original URL
    @GetMapping("/s/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        Optional<String> originalUrl = urlService.getOriginalUrl(shortCode);

        if (originalUrl.isPresent()) {
            // 302 redirect to original URL
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(originalUrl.get()))
                    .build();
        }

        return ResponseEntity.notFound().build();
    }

    // ✅ GET /stats/{shortCode} — Get click stats for a short URL
    @GetMapping("/stats/{shortCode}")
    public ResponseEntity<Map<String, Object>> getStats(@PathVariable String shortCode) {
        Optional<Url> url = urlService.getUrlStats(shortCode);

        if (url.isPresent()) {
            Url u = url.get();
            Map<String, Object> response = new HashMap<>();
            response.put("shortCode", u.getShortCode());
            response.put("originalUrl", u.getOriginalUrl());
            response.put("clickCount", u.getClickCount());
            response.put("createdAt", u.getCreatedAt());
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Short URL not found"));
    }

    // ✅ GET /urls — Get all shortened URLs
    @GetMapping("/urls")
    public ResponseEntity<List<Url>> getAllUrls() {
        return ResponseEntity.ok(urlService.getAllUrls());
    }

    // ✅ DELETE /urls/{shortCode} — Delete a short URL
    @DeleteMapping("/urls/{shortCode}")
    public ResponseEntity<Map<String, String>> deleteUrl(@PathVariable String shortCode) {
        boolean deleted = urlService.deleteUrl(shortCode);

        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "URL deleted successfully"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Short URL not found"));
    }

    // ✅ GET / — Welcome message
    @GetMapping("/")
    public ResponseEntity<Map<String, String>> home() {
        return ResponseEntity.ok(Map.of(
                "message", "Welcome to CodeAlpha URL Shortener!",
                "endpoints", "POST /shorten | GET /s/{code} | GET /stats/{code} | GET /urls | DELETE /urls/{code}"
        ));
    }
}
