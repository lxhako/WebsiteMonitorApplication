package de.altamedfrankfurt.websitemonitor.observer;

public interface Observer {
    void update(String websiteUrl, String message);
}
