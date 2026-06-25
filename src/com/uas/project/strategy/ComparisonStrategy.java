//Von: Theodor Adam
//SWE-D SS2026 Sheet 6

package com.uas.project.strategy;
import java.util.Map;
import java.util.HashMap;

public interface ComparisonStrategy{
    public String getLastValue(String url);
    public boolean checkForUpdate(String url, String lastValue);
}