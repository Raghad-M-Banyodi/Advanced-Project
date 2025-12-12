package template;

import core.Event;
import core.IEventProcessor;
import decorator.*;
import observe.EventObserver;
import pool.Connection;
import validation.EventValidator;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractEventProcessor implements IEventProcessor {

    private final List<EventObserver> observers = new ArrayList<>();
    protected final EventValidator validator;

    protected AbstractEventProcessor(EventValidator validator) {
        this.validator = validator;
    }

    public void addObserver(EventObserver observer) {
        observers.add(observer);
    }

    @Override
    public final void process(Event event) {
        if (!validator.isValid(event)) {
            System.out.println("Invalid event");
            return;
        }

        event.setId(generateId(event));

        Connection conn = acquireConnection();
        try {
            String data = buildTransformerChain().transform(event, event.getPayload());
            event.setProcessedData(data);
            persist(conn, event, data);
            postProcess(event, data);
            notifyObservers(event, data);

        } finally {
            releaseConnection(conn);
        }
    }


    private void notifyObservers(Event event, String finalData) {
        for (EventObserver o : observers) {
            o.onEventProcessed(event, finalData);
        }
    }

    protected String generateId(Event event) {
        return System.currentTimeMillis() + "-" + Math.abs(event.getPayload().hashCode());
    }

    protected PayloadTransformer buildTransformerChain() {
        PayloadTransformer t = new BaseTransformer();
        t = new MetadataDecorator(t);
        t = new EncryptDecorator(t);
        t = new CompressDecorator(t);
        return t;
    }

    protected abstract Connection acquireConnection();
    protected abstract void releaseConnection(Connection conn);
    protected abstract void persist(Connection conn, Event event, String data);
    protected abstract void postProcess(Event event, String finalData);
}