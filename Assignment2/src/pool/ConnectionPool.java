package pool;

import java.util.*;

public class ConnectionPool {
    private final int maxConnections;
    private final Queue<Connection> available = new ArrayDeque<>();
    private final Set<Connection> inUse = new HashSet<>();
    private int created = 0;

    public ConnectionPool(int maxConnections) {
        this.maxConnections = maxConnections;
    }

    public synchronized Connection acquire() {
        if (!available.isEmpty()) {
            Connection c = available.poll();
            inUse.add(c);
            return c;
        }

        if (created < maxConnections) {
            Connection c = new Connection("C" + (++created));
            inUse.add(c);
            return c;
        }

        throw new IllegalStateException("No available connections in the pool.");
    }

    public synchronized void release(Connection conn) {
        if (conn == null) return;

        if (inUse.remove(conn)) {
            available.offer(conn);
        }
    }
}