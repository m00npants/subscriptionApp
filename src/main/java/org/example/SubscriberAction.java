package org.example;

@FunctionalInterface
public interface SubscriberAction {
    void run(Subscriber subscriber);
}