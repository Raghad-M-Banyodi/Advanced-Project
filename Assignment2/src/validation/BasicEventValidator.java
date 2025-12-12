package validation;

import core.Event;

public class BasicEventValidator  implements EventValidator {
    @Override
    public boolean isValid(Event event) {
        return event != null
                && event.getPayload() != null
                && !event.getPayload().isEmpty();
    }
}
