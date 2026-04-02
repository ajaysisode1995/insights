// util/SlugService.java
package com.ajay.insights.service.impl;

import com.ajay.insights.repo.PostRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class SlugService {

    private final PostRepo postRepository;

    private static final Pattern NON_LATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]+");

    public String generateUniqueSlug(String title) {
        String slug = toSlug(title);
        String baseSlug = slug;
        int count = 1;

        while (postRepository.findBySlug(slug).isPresent()) {
            slug = baseSlug + "-" + count++;
        }

        return slug;
    }

    private String toSlug(String input) {
        if (input == null) return "";

        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String noAccents = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        String noWhitespace = WHITESPACE.matcher(noAccents).replaceAll("-");
        String clean = NON_LATIN.matcher(noWhitespace).replaceAll("");
        return clean.toLowerCase(Locale.ENGLISH);
    }
}