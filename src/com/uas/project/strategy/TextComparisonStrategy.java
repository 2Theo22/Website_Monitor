package com.uas.project.strategy;

import java.util.HashMap;
import java.util.Map;

public class TextComparisonStrategy implements ComparisonStrategy {
    private Map<String, String> lastValues = new HashMap<>();

    @Override
    public String getLastValue(String url) {
        return lastValues.getOrDefault(url, "old text");
    }

    @Override
    public boolean checkForUpdate(String url, String lastValue) {
        String newValue = "new text";
        boolean hasUpdate = !newValue.equals(lastValue);
        if (hasUpdate) {
            lastValues.put(url, newValue);
        }
        return hasUpdate;
    }
}