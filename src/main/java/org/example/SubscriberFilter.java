package org.example;

@FunctionalInterface
public interface SubscriberFilter {
    boolean matches(Subscriber subscriber);
}