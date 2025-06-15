package de.altamedfrankfurt.websitemonitor.strategy;

public interface ComparisonStrategy {
    boolean hasChanged(String oldContent, String newContent);
    String getChangeDetails();
}
