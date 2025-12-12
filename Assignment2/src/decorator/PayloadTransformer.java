package decorator;

import core.Event;

public interface PayloadTransformer {

        String transform(Event event, String data);
}
