package strategy;

import core.Event;

public class SecurityEventHandler  implements EventHandler {
    @Override
    public void handle(Event event, String finalData) {
        System.out.println("[SECURITY] extra analysis for " + event.getId());
    }}
