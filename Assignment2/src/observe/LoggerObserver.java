package observe;

import core.Event;

public class LoggerObserver implements EventObserver {
    @Override
    public void onEventProcessed(Event event, String finalData) {
        System.out.println("[LOG] Processed event " + event.getId() + " type " + event.getType());
    }
}
