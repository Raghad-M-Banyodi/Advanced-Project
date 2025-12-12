package observe;

import core.Event;

public class DashboardObserver implements EventObserver {
    @Override
    public void onEventProcessed(Event event, String finalData) {
        System.out.println("[Dashboard] metrics updated for"+ event.getId()+ event.getPayload());
    }
}
