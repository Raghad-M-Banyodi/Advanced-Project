package proxy;

import core.Event;

public class SimpleAuthService {
    public boolean canProcess(Event event) {
        if (event == null) return false;

        return !"SYSTEM".equals(event.getType());
    }
}
