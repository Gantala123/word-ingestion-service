package com.radware.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TextParserService {
    public List<String> tokenize(String text) {
        if (text == null || text.isBlank()) return List.of();
        return Arrays.stream(text.toLowerCase().split("[^a-z0-9']+"))
                     .filter(t -> !t.isBlank())
                     .toList();
    }
}
