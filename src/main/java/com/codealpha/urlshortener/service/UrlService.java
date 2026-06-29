package com.codealpha.urlshortener.service;

import com.codealpha.urlshortener.model.Url;
import com.codealpha.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    @Value("${app.base-url}")
    private String baseUrl;

    // Characters used to generate short codes
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SHORT_CODE_LENGTH = 6;

    // Create a short URL from a long URL
    public String createShortUrl(String originalUrl) {
        // Generate a unique short code
        String shortCode = generateUniqueShortCode();

        // Save to database
        Url url = new Url(originalUrl, shortCode);
        urlRepository.save(url);

        // Return the full short URL
        return baseUrl + "/s/" + shortCode;
    }

    // Get the original URL from a short code (and count the click)
    public Optional<String> getOriginalUrl(String shortCode) {
        Optional<Url> urlOptional = urlRepository.findByShortCode(shortCode);

        if (urlOptional.isPresent()) {
            Url url = urlOptional.get();
            // Increment click count
            url.setClickCount(url.getClickCount() + 1);
            urlRepository.save(url);
            return Optional.of(url.getOriginalUrl());
        }

        return Optional.empty();
    }

    // Get all URLs (for admin view)
    public List<Url> getAllUrls() {
        return urlRepository.findAll();
    }

    // Get stats for a specific short code
    public Optional<Url> getUrlStats(String shortCode) {
        return urlRepository.findByShortCode(shortCode);
    }

    // Delete a short URL
    public boolean deleteUrl(String shortCode) {
        Optional<Url> url = urlRepository.findByShortCode(shortCode);
        if (url.isPresent()) {
            urlRepository.delete(url.get());
            return true;
        }
        return false;
    }

    // Generate a random unique 6-character short code
    private String generateUniqueShortCode() {
        String shortCode;
        do {
            shortCode = generateRandomCode();
        } while (urlRepository.existsByShortCode(shortCode)); // keep trying if code already exists
        return shortCode;
    }

    private String generateRandomCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < SHORT_CODE_LENGTH; i++) {
            sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }
}
