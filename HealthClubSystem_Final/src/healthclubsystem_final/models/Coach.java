package healthclubsystem_final.models;

public class Coach extends User {

    private static final String ROLE = "Coach";

    public Coach(String id, String username, String password, String name) {
        super(id, username, password, name, ROLE);
    }

    @Override
    public String toFileString() {
        return id + "," + username + "," + password + "," + name + "," + role;
    }
}
