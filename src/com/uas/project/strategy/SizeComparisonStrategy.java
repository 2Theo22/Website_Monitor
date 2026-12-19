package com.uas.project.strategy;

import java.io.IOException;

public class SizeComparisonStrategy implements ComparisonStrategy {
    @Override
    public String getName() {
        return "Size";
    }

    @Override
    public String getValue(String url) throws IOException {
        return String.valueOf(HttpFetcher.fetch(url).length);
    }
}

