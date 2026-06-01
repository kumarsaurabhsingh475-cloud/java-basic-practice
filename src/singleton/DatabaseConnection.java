package singleton;

public final class DatabaseConnection {

    // Step 1: Private static instance
    private static DatabaseConnection instance;

    // Step 2: Instance fields (NOT static)
    private final String url;
    private final String password;

    // Step 3: Private constructor that initializes fields
    private DatabaseConnection(String url, String password) {
        this.url = url;
        this.password = password;
    }

    // Step 4: Public method to initialize (only once)
    public static synchronized DatabaseConnection getInstance(String url, String password) {
        if (instance == null) {
            instance = new DatabaseConnection(url, password);
        }
        return instance;
    }

    // Step 5: Getters (no setters — immutability)
    public String getUrl() {
        return url;
    }

    public String getPassword() {
        return password;
    }

    // Step 6: Example method
    public void connect() {
        System.out.println("Connecting to " + url + " using password " + password);
    }

    @Override
    public String toString() {
        return "DatabaseConnection{" +
                "url='" + url + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}

