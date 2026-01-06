package healthclubsystem_final.models;

public abstract class User {

    protected String id;
    protected String username;
    protected String password;
    protected String name;
    protected String role;

    protected User(String id, String username, String password, String name, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
    }

    /* ===================== GETTERS ===================== */

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    /* ===================== SETTERS ===================== */

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    /* ===================== FILE ===================== */

    public abstract String toFileString();
}
