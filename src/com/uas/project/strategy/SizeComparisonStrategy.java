package com.uas.project.strategy;
import java.util.HashMap;
import java.util.Map;

public class SizeComparisonStrategy implements ComparisonStrategy{
    private Map<String, String> lastValues = new HashMap<>();
    @Override
    public String getLastValue(String url) {
        return lastValues.getOrDefault(url, "1234"); //Mock value
    }

    @Override
    public boolean checkForUpdate(String url, String lastValue){
        String newValue = "2222"; //Mock value
        boolean hasUpdate = !newValue.equals(lastValue);
        if (hasUpdate) {
            lastValues.put(url, newValue);
        }
        return hasUpdate;
    }
}

