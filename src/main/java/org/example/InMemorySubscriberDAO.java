package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemorySubscriberDAO implements SubscriberDAO {

    private final List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void save(Subscriber subscriber) {
        subscribers.removeIf(s -> s.getId() == subscriber.getId());
        subscribers.add(subscriber);
    }

    @Override
    public List<Subscriber> findAll() {
        return new ArrayList<>(subscribers);
    }

    @Override
    public Optional<Subscriber> findById(int id) {
        return subscribers.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }
}