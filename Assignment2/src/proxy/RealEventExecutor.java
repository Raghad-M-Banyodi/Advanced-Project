package proxy;

import core.Event;
import persistence.DatabaseRepository;
import pool.Connection;

public class RealEventExecutor implements EventExecutor {

    private final DatabaseRepository repository;

    public RealEventExecutor(DatabaseRepository repository) {
        this.repository = repository;
    }

    @Override
    public void execute(Event event, Connection conn) {
        repository.save(conn, event.getId(), event.getProcessedData());
    }
}
