package de.altamedfrankfurt.websitemonitor.strategy;

public class HtmlComparisonStrategy implements ComparisonStrategy {
    private StringBuilder diffResult = new StringBuilder();

    @Override
    public boolean hasChanged(String oldContent, String newContent) {
        diffResult.setLength(0);

        if (!oldContent.equals(newContent)) {
            int oldLength = oldContent.length();
            int newLength = newContent.length();

            diffResult.append("HTML length changed: ").append(oldLength)
                    .append(" → ").append(newLength).append("\n");

            diffResult.append("Raw HTML has changed.\n");
            return true;
        }
        return false;
    }

    @Override
    public String getChangeDetails() {
        return diffResult.toString();
    }
}
