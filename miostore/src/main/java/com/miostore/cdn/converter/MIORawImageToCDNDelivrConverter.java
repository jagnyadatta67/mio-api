package com.miostore.cdn.converter;

import org.apache.commons.lang3.StringUtils;

public class MIORawImageToCDNDelivrConverter {
    public static String convertToCdnUrl(String githubRawUrl) {
        if (githubRawUrl == null || !githubRawUrl.contains("githubusercontent.com")) {
            return StringUtils.EMPTY;
        }

        // Example Input:
        // https://raw.githubusercontent.com/jagnyadatta67/mio/refs/heads/main/images/pack-hero.png
        //
        // Desired Output:
        // https://cdn.jsdelivr.net/gh/jagnyadatta67/mio@main/images/pack-hero.png

        // Step 1: Remove the "https://raw.githubusercontent.com/"
        String trimmed = githubRawUrl.replace("https://raw.githubusercontent.com/", "");

        // Step 2: Split into parts
        String[] parts = trimmed.split("/");

        // Expected parts: [user, repo, refs, heads, branch, path...]
        if (parts.length < 6) {
            throw new IllegalArgumentException("Unexpected GitHub raw URL format");
        }

        String user = parts[0];
        String repo = parts[1];
        String branch = parts[4]; // main (after refs/heads)
        String path = String.join("/", java.util.Arrays.copyOfRange(parts, 5, parts.length));

        // Step 3: Build final JSDelivr URL
        return String.format("https://cdn.jsdelivr.net/gh/%s/%s@%s/%s", user, repo, branch, path);
    }
}
