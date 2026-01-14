package org.example;

public final class SubscriberRules {

    private SubscriberRules() {}

    // 1. Active subscriber
    public static final SubscriberFilter IS_ACTIVE =
            Subscriber::isActive;

    // 2. Expiring subscription (0 or 1 month)
    public static final SubscriberFilter IS_EXPIRING =
            s -> s.getMonthsRemaining() <= 1;

    // 3. Active AND expiring
    public static final SubscriberFilter IS_ACTIVE_AND_EXPIRING =
            s -> s.isActive() && s.getMonthsRemaining() <= 1;

    // 4. By plan
    public static SubscriberFilter byPlan(Plan plan) {
        return s -> s.getPlan() == plan;
    }

    // 5. Paying subscriber (BASIC or PRO)
    public static final SubscriberFilter IS_PAYING =
            s -> s.getPlan() == Plan.BASIC || s.getPlan() == Plan.PRO;

    // 6. Extend subscription
    public static SubscriberAction extendMonths(int months) {
        return s -> s.setMonthsRemaining(s.getMonthsRemaining() + months);
    }

    // 7. Deactivate subscriber
    public static final SubscriberAction DEACTIVATE =
            s -> s.setActive(false);
}