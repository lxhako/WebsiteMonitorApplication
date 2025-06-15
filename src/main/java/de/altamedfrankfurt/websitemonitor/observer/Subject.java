package de.altamedfrankfurt.websitemonitor.observer;

public interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String websiteUrl, String message);
}
