package proxy;

import core.Event;
import pool.Connection;

public interface EventExecutor {
    void execute(Event event, Connection conn);

}
