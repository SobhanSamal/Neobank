package com.neobank360.service;

import java.util.*;

public class CategoryMapper {

    private static final Map<String, List<String>> mapping = new HashMap<>();

    static {
        mapping.put("GROCERIES", List.of("grocery", "supermarket", "food"));
        mapping.put("UTILITIES", List.of("electric", "water", "bill"));
        mapping.put("RENT", List.of("rent"));
        mapping.put("ENTERTAINMENT", List.of("movie", "netflix", "game"));
        mapping.put("TRANSFER", List.of("transfer", "bank"));
    }

    public static String mapDescription(String description) {

        if (description == null) return "OTHER";

        String lower = description.toLowerCase();

        for (Map.Entry<String, List<String>> entry : mapping.entrySet()) {
            for (String keyword : entry.getValue()) {
                if (lower.contains(keyword)) {
                    return entry.getKey();
                }
            }
        }

        return "OTHER";
    }
}