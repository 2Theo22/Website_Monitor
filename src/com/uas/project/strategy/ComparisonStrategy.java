//Von: Theodor Adam
//SWE-D SS2026 Sheet 6

package com.uas.project.strategy;

public interface ComparisonStrategy{
    public String getLastValue(String url);
    public boolean checkForUpdate(String url, String lastValue);
}