package connection.model;

// Conexion para MySQL
public class MySqlConnectionConfig extends ConnectionConfig {
    private String host;
    private int port;

    public MySqlConnectionConfig(String host, int port, String user, String password) {
        super(user, password);
        this.host = host;
        this.port = port;
    }
    
    // Getters y Setters
    public int getPort() { return port; }
    public String getHost() { return host; }
    
    public void setHost(String host) { this.host = host; }
    public void setPort(int port) { this.port = port; }

    public String getJdbcUrl() {
        return "jdbc:mysql://" + host + ":" + port;
    }
}

