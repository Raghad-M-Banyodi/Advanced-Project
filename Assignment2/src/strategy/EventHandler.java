package strategy;

import core.Event;

public interface EventHandler {
    void handle(Event event, String finalData);
}
