package de.altamedfrankfurt.websitemonitor.observer;

import de.altamedfrankfurt.websitemonitor.strategy.*;
import org.jsoup.Jsoup;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WebsiteMonitor implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String lastContent = "";
    private ComparisonStrategy primaryStrategy;

    public WebsiteMonitor(ComparisonStrategy primaryStrategy) {
        this.primaryStrategy = primaryStrategy;
    }

    public void setPrimaryStrategy(ComparisonStrategy strategy) {
        this.primaryStrategy = strategy;
    }

    public void checkForUpdate(String websiteUrl) {
        try {
            String currentContent = Jsoup.connect(websiteUrl)
                    .timeout(10000)
                    .get()
                    .html();

            if (primaryStrategy.hasChanged(lastContent, currentContent)) {
                StringBuilder message = new StringBuilder("Website content has changed.\n\n");

                // Include all strategies in the email
                List<ComparisonStrategy> allStrategies = List.of(
                        primaryStrategy,
                        new TextComparisonStrategy(),
                        new HtmlComparisonStrategy(),
                        new SizeComparisonStrategy()
                );

                for (ComparisonStrategy strategy : allStrategies) {
                    // Skip duplicate re-check if already done
                    if (!(strategy == primaryStrategy)) {
                        strategy.hasChanged(lastContent, currentContent);
                    }

                    message.append("[").append(strategy.getClass().getSimpleName()).append("]\n");
                    message.append(strategy.getChangeDetails()).append("\n");
                }

                notifyObservers(websiteUrl, message.toString());
                lastContent = currentContent;
            } else {
                System.out.println("No changes detected.");
            }

        } catch (IOException e) {
            System.err.println("Failed to fetch website: " + e.getMessage());
        }
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String websiteUrl, String message) {
        for (Observer observer : observers) {
            observer.update(websiteUrl, message);
        }
    }
}
