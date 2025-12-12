package strategy;

import java.util.HashMap;
import java.util.Map;

public class EventHandlerRegistry {
    private final Map<String, EventHandler> handlers = new HashMap<>();

    public void register(String type, EventHandler handler) {
        handlers.put(type, handler);
    }

    public EventHandler getHandler(String type) {
        EventHandler h = handlers.get(type);
        if (h == null) throw new IllegalArgumentException("No handler for type: " + type);
    return h;
    }}
