package healthclubsystem_final.filehandler;

import healthclubsystem_final.models.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    public static final String USERS_FILE   = "data/users.txt";
    public static final String MEMBERS_FILE = "data/members.txt";
    public static final String COACHES_FILE = "data/coaches.txt";

    /* ===================== LOGIN ===================== */

    public static User login(String username, String password) {
        for (String line : FileHandler.readFile(USERS_FILE)) {
            User user = parseUser(line);
            if (user != null
                    && user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    private static User parseUser(String line) {
        String[] arr = line.split(",");
        if (arr.length < 5) return null;

        String id       = arr[0];
        String username = arr[1];
        String password = arr[2];
        String name     = arr[3];
        String role     = arr[4];

        switch (role) {
            case "Admin":
                return new Admin(id, username, password, name);

            case "Coach":
                return new Coach(id, username, password, name);

            case "Member":
                if (arr.length >= 8) {
                    return new Member(
                            id,
                            username,
                            password,
                            name,
                            arr[5],
                            arr[6],
                            arr[7]
                    );
                }
                return null;

            default:
                return null;
        }
    }

    /* ===================== USERS ===================== */

    public static void addUser(User user) {
        FileHandler.appendToFile(USERS_FILE, user.toFileString());
    }

    /* ===================== COACHES ===================== */

    public static List<Coach> loadCoaches() {
        List<Coach> coaches = new ArrayList<>();

        for (String line : FileHandler.readFile(COACHES_FILE)) {
            Coach coach = parseCoach(line);
            if (coach != null) {
                coaches.add(coach);
            }
        }
        return coaches;
    }

    private static Coach parseCoach(String line) {
        String[] arr = line.split(",");
        if (arr.length < 4) return null;

        return new Coach(
                arr[0],
                arr[1],
                arr[2],
                arr[3]
        );
    }

    /* ===================== MEMBERS ===================== */

    public static List<Member> loadMembers() {
        List<Member> members = new ArrayList<>();

        for (String line : FileHandler.readFile(MEMBERS_FILE)) {
            Member member = parseMember(line);
            if (member != null) {
                members.add(member);
            }
        }
        return members;
    }

    private static Member parseMember(String line) {
        String[] arr = line.split(",");
        if (arr.length < 8) return null;

        return new Member(
                arr[0],
                arr[1],
                arr[2],
                arr[3],
                arr[5],
                arr[6],
                arr[7]
        );
    }
}
