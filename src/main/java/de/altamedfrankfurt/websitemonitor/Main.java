package de.altamedfrankfurt.websitemonitor;

import de.altamedfrankfurt.websitemonitor.observer.UserSubscriber;
import de.altamedfrankfurt.websitemonitor.observer.WebsiteMonitor;
import de.altamedfrankfurt.websitemonitor.strategy.TextComparisonStrategy;

public class Main {
    public static void main(String[] args) {
        WebsiteMonitor monitor = new WebsiteMonitor(new TextComparisonStrategy());

        UserSubscriber user1 = new UserSubscriber("leoxhako@hotmail.com"); // Replace with your real address
        monitor.registerObserver(user1);

        monitor.checkForUpdate("https://altamedfrankfurt.de");
    }
}
