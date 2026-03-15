package connection.model;

// Conexion para H2.
public class H2ConnectionConfig extends ConnectionConfig {
    private String path;

    public H2ConnectionConfig(String path, String user, String password) {
        super(user, password);
        this.path = path;
    }

    public String getJdbcUrl() {
        return "jdbc:h2:" + path;
    }
}

