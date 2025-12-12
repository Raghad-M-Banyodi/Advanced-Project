package pool;

public class Connection {
    private final String id;

    public Connection(String id) {
        this.id = id;
    }

    public void execute(String query) {
        System.out.println("[Conn " + id + "] Executing: " + query);
    }
}
