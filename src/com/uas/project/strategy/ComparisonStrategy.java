
package com.uas.project.strategy;

import java.io.IOException;

public interface ComparisonStrategy {
    String getName();
    String getValue(String url) throws IOException;

    default boolean hasChanged(String oldValue, String newValue) {
        return !oldValue.equals(newValue);
    }
}