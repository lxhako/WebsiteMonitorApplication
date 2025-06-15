package de.altamedfrankfurt.websitemonitor.strategy;

public class SizeComparisonStrategy implements ComparisonStrategy {
    private String message = "";

    @Override
    public boolean hasChanged(String oldContent, String newContent) {
        int oldSize = oldContent.length();
        int newSize = newContent.length();

        if (oldSize != newSize) {
            message = "Page size changed: " + oldSize + " → " + newSize + " characters.";
            return true;
        }

        return false;
    }

    @Override
    public String getChangeDetails() {
        return message;
    }
}
