package prototype;

import core.Event;

import java.util.HashMap;
import java.util.Map;

public class EventTemplateRegistry {
    private final Map<String, Event> templates = new HashMap<>();

    public void register(String name, Event template) {
        templates.put(name, template);
    }

    public Event create(String name) {
        Event t = templates.get(name);
        if (t == null) throw new IllegalArgumentException("No template: " + name);
        return t.clone();
    }
}
