package observe;

import core.Event;

public class SecurityMonitorObserver implements EventObserver {
    @Override
    public void onEventProcessed(Event event, String finalData) {
        if ("SECURITY".equals(event.getType())) {
            System.out.println("[SecurityMonitor] alert for " + event.getId());
        }
    }}
