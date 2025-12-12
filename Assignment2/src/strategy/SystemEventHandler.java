package strategy;

import core.Event;

public class SystemEventHandler implements EventHandler {
    @Override
    public void handle(Event event, String finalData) {
        System.out.println("[SYSTEM] system audit log " + event.getId());
    }
}
