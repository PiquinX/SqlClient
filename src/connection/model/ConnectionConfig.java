package connection.model;

// Clase abstracta que define la estructura de una Conexion.
public abstract class ConnectionConfig {
    private String user;
    private String password;

    public ConnectionConfig(String user, String password) {
        this.user = user;
        this.password = password;
    }

    public String getUser() { return user; }
    public String getPassword() { return password; }
    
    public void setPassword(String password) { this.password = password; }
    public void setUser(String user) { this.user = user; }

    // Metodo abstracto que debe ser sobreescrito para que cada clase utilice su propia url.
    public abstract String getJdbcUrl();
}
