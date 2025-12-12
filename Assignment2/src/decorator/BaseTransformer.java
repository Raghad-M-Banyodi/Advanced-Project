package decorator;

import core.Event;

public class BaseTransformer  implements PayloadTransformer {
    @Override
    public String transform(Event event, String data) {
        return data;
    }
}
