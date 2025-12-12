package proxy;

import core.Event;
import core.Permission;
import core.User;
import pool.Connection;
import pool.ConnectionPool;

public class SecuredEventExecutorProxy  implements EventExecutor {

    private final EventExecutor real;
    private final ConnectionPool pool;

    public SecuredEventExecutorProxy(EventExecutor real, ConnectionPool pool) {
        this.real = real;
        this.pool = pool;
    }

    @Override
    public void execute(Event event, Connection ignored) {
        User user = event.getRequestedBy();
        if (user == null) throw new IllegalStateException("Event has no requesting user.");

        Permission required = Permission.valueOf(event.getType());
        if (!user.hasPermission(required)) {
            throw new SecurityException("User " + user.getName()
                    + " is not allowed to execute event type " + event.getType());
        }

        long start = System.currentTimeMillis();
        System.out.println("[Proxy] User  starting event"+
                user.getName()+event.getId()+ event.getType());

        Connection conn = pool.acquire();
        try {
            real.execute(event, conn);
        } finally {
            pool.release(conn);
            long duration = System.currentTimeMillis() - start;
            System.out.printf("[Proxy] Event %s finished in %d ms%n", event.getId(), duration);
        }
    }
}
