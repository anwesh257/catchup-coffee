// AI-Generated Code - 2025-03-27 - Claude
package com.catchup.coffee.model;

import java.util.List;

/**
 * A titled group of drinks (e.g. Hot Coffees or a cold subcategory).
 */
public record MenuSection(
        String title,
        String emoji,
        String categoryImageUrl,
        List<MenuItem> items
) {}
