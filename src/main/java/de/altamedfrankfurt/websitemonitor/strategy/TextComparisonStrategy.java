package de.altamedfrankfurt.websitemonitor.strategy;

import org.jsoup.Jsoup;

public class TextComparisonStrategy implements ComparisonStrategy {
    private StringBuilder diffResult = new StringBuilder();

    @Override
    public boolean hasChanged(String oldContent, String newContent) {
        String oldText = Jsoup.parse(oldContent).text();
        String newText = Jsoup.parse(newContent).text();

        diffResult.setLength(0); // clear previous

        if (!oldText.equals(newText)) {
            String[] oldLines = oldText.split("\\r?\\n");
            String[] newLines = newText.split("\\r?\\n");

            for (int i = 0; i < Math.max(oldLines.length, newLines.length); i++) {
                String oldLine = i < oldLines.length ? oldLines[i] : "";
                String newLine = i < newLines.length ? newLines[i] : "";

                if (!oldLine.equals(newLine)) {
                    diffResult.append("Changed line ").append(i + 1).append(":\n")
                            .append("OLD: ").append(oldLine).append("\n")
                            .append("NEW: ").append(newLine).append("\n\n");
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public String getChangeDetails() {
        return diffResult.toString();
    }
}
