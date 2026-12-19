package com.uas.project.strategy;

import java.io.IOException;

public class HTMLContentStrategy implements ComparisonStrategy {
    @Override
    public String getName() {
        return "HTML content";
    }

    @Override
    public String getValue(String url) throws IOException {
        return HttpFetcher.sha256(HttpFetcher.fetch(url));
    }
    }

