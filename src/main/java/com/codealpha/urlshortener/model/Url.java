package com.codealpha.urlshortener.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
@Data
@NoArgsConstructor
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The original long URL
    @Column(nullable = false, length = 2048)
    private String originalUrl;

    // The unique short code (e.g., "abc123")
    @Column(nullable = false, unique = true)
    private String shortCode;

    // When this URL was created
    private LocalDateTime createdAt;

    // How many times this short URL was clicked
    private Long clickCount = 0L;

    public Url(String originalUrl, String shortCode) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.createdAt = LocalDateTime.now();
        this.clickCount = 0L;
    }
}
