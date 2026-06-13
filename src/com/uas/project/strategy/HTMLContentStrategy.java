package com.uas.project.strategy;


class HTMLContentStrategy implements ComparisonStrategy{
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