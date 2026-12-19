package com.uas.project.strategy;

import java.io.IOException;
import java.nio.charset.StandardCharsets;


public class TextComparisonStrategy implements ComparisonStrategy {
    @Override
    public String getName() {
        return "Visible text";
    }

    @Override
    public String getValue(String url) throws IOException {
        String html = new String(HttpFetcher.fetch(url), StandardCharsets.UTF_8);
        String text = html
                .replaceAll("(?is)<script.*?</script>", " ")
                .replaceAll("(?is)<style.*?</style>", " ")
                .replaceAll("(?s)<!--.*?-->", " ")
                .replaceAll("(?s)<[^>]+>", " ")
                .replaceAll("\\s+", " ")
                .trim();
        return HttpFetcher.sha256(text.getBytes(StandardCharsets.UTF_8));
    }
}
