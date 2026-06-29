package com.codealpha.urlshortener.repository;

import com.codealpha.urlshortener.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {

    // Find URL by short code
    Optional<Url> findByShortCode(String shortCode);

    // Check if short code already exists
    boolean existsByShortCode(String shortCode);
}
