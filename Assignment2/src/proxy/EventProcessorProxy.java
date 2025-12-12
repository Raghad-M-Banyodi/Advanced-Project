package proxy;

import core.Event;
import core.IEventProcessor;

public class EventProcessorProxy  implements IEventProcessor {
    private final IEventProcessor realProcessor;
    private final SimpleAuthService auth;

    public EventProcessorProxy(IEventProcessor realProcessor, SimpleAuthService auth) {
        this.realProcessor = realProcessor;
        this.auth = auth;
    }

    @Override
    public void process(Event event) {
        if (!auth.canProcess(event)) {
            System.out.println("[Proxy] Unauthorized event type: " + (event != null ? event.getType() : "null"));
            return;
        }
        System.out.println("[Proxy] Allowed: processing " + event.getType());
        realProcessor.process(event);
    }
}
