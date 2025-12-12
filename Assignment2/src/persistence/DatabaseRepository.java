package persistence;

import pool.Connection;

public class DatabaseRepository {
    public void save(Connection conn, String id, String data) {
        conn.execute("SAVE event id=" + id + " data=" + data);
        System.out.println("[DB] Saved " + id + ":" + data);
    }
}
