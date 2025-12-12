package strategy;

import core.Event;

public class UserEventHandler implements EventHandler {
    @Override
    public void handle(Event event, String finalData) {
        System.out.println("[USER] user-specific step for " + event.getId());
    }
}
