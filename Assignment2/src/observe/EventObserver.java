package observe;

import core.Event;

public interface EventObserver {
    void onEventProcessed(Event event, String finalData);
}
