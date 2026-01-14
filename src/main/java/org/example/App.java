package org.example;

import java.util.List;

import static org.example.SubscriberRules.*;

public class App {

    public void start() {

        SubscriberDAO dao = new InMemorySubscriberDAO();
        SubscriberProcessor processor = new SubscriberProcessor();

        // Seed data
        dao.save(new Subscriber(1, "alice@demo.com", Plan.FREE, true, 0));
        dao.save(new Subscriber(2, "bob@demo.com", Plan.BASIC, true, 1));
        dao.save(new Subscriber(3, "carol@demo.com", Plan.PRO, true, 5));
        dao.save(new Subscriber(4, "dave@demo.com", Plan.FREE, false, 2));
        dao.save(new Subscriber(5, "eve@demo.com", Plan.PRO, true, 1));

        List<Subscriber> all = dao.findAll();

        System.out.println("=== Active subscribers ===");
        processor.findSubscribers(all, IS_ACTIVE)
                .forEach(System.out::println);

        System.out.println("\n=== Expiring subscriptions ===");
        processor.findSubscribers(all, IS_EXPIRING)
                .forEach(System.out::println);

        System.out.println("\n=== Active AND expiring ===");
        processor.findSubscribers(all, IS_ACTIVE_AND_EXPIRING)
                .forEach(System.out::println);

        System.out.println("\n=== Extend subscriptions for active, paying, expiring (+3 months) ===");
        SubscriberFilter activePayingExpiring =
                s -> IS_ACTIVE.matches(s) &&
                        IS_EXPIRING.matches(s) &&
                        IS_PAYING.matches(s);

        processor.applyToMatching(all, activePayingExpiring, extendMonths(3));
        all.forEach(System.out::println);

        System.out.println("\n=== Deactivate expired FREE subscribers ===");
        SubscriberFilter expiredFree =
                s -> s.getPlan() == Plan.FREE && s.getMonthsRemaining() == 0;

        processor.applyToMatching(all, expiredFree, DEACTIVATE);
        all.forEach(System.out::println);

        System.out.println("\n=== PRO subscribers ===");
        processor.findSubscribers(all, byPlan(Plan.PRO))
                .forEach(System.out::println);
    }
}