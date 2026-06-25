package com.uas.project.strategy;
import java.util.Map;
import java.util.HashMap;


public class HTMLContentStrategy implements ComparisonStrategy{
    private Map<String, String> lastValues = new HashMap<>();
    public String getLastValue(String url){
        return lastValues.getOrDefault(url, "<html>old</html>");
    }

    @Override
    public boolean checkForUpdate(String url, String lastValue){
        String newValue = "<html>new</html>";
        boolean hasUpdate = !newValue.equals(lastValue);
        if (hasUpdate){
            lastValues.put(url, newValue);
        }
        return hasUpdate;
    }
}