
package com.gaurav.creatorintelligence.creator;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.regex.*;

@RestController
@RequestMapping("/api/creators")
public class CreatorController {

    private final CreatorRepository repo;

    public CreatorController(CreatorRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Creator> all() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Creator c) {
        if (repo.findByUsernameIgnoreCase(c.getUsername()).isPresent()) {
            return ResponseEntity.status(409)
                    .body("Username already exists");
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repo.save(c));
    }

    // Add multiple Instagram creators
    @PostMapping("/bulk")
    public ResponseEntity<?> bulk(
            @RequestBody List<String> profiles) {

        if (profiles == null || profiles.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Profile list cannot be empty");
        }

        List<Creator> toSave = new ArrayList<>();
        List<String> skipped = new ArrayList<>();
        List<String> invalid = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        Pattern pattern = Pattern.compile(
            "(?i)^(?:https?://)?(?:www\\.)?instagram\\.com/([^/?#]+)/?$"
        );

        for (String profile : profiles) {

            if (profile == null || profile.isBlank()) {
                invalid.add(String.valueOf(profile));
                continue;
            }

            String clean = profile.trim().split("[?#]", 2)[0];

            Matcher matcher = pattern.matcher(clean);

            String username;

            if (matcher.matches()) {
                username = matcher.group(1);
            } else if (clean.matches("[A-Za-z0-9._]{1,30}")) {
                username = clean;
            } else {
                invalid.add(profile);
                continue;
            }

            String key = username.toLowerCase(Locale.ROOT);

            if (!seen.add(key)
                    || repo.findByUsernameIgnoreCase(username).isPresent()) {
                skipped.add(username);
                continue;
            }

            Creator creator = new Creator();
            creator.setUsername(username);
            creator.setProfileUrl(
                "https://www.instagram.com/" + username + "/"
            );

            toSave.add(creator);
        }

        List<Creator> saved = repo.saveAll(toSave);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("addedCount", saved.size());
        response.put("skippedCount", skipped.size());
        response.put("invalidCount", invalid.size());
        response.put("added", saved);
        response.put("skipped", skipped);
        response.put("invalid", invalid);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
