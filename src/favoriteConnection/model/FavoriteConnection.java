package favoriteConnection.model;

import connection.model.MySqlConnectionConfig;

public class FavoriteConnection {
    private final int id;
    private String name;
    private MySqlConnectionConfig config;

    public FavoriteConnection(int id, String name, MySqlConnectionConfig config) {
        this.id = id;
        this.name = name;
        this.config = config;
    }

    // getters y setters.
    public int getId() { return id; }

    public String getName() { return name; }
    public String getShortenedName () { return name.length() > 9 ? name.substring(0, 7) + "..." : name; } 
    public void setName(String name) { this.name = name; }

    public MySqlConnectionConfig getConfig() { return config; }
    public void setConfig(MySqlConnectionConfig config) { this.config = config; }
}