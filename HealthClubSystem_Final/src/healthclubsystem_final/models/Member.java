package healthclubsystem_final.models;

public class Member extends User {

    private static final String ROLE = "Member";

    private String coachId;
    private String subscriptionEnd;
    private String schedule;

    public Member(
            String id,
            String username,
            String password,
            String name,
            String coachId,
            String subscriptionEnd,
            String schedule
    ) {
        super(id, username, password, name, ROLE);
        this.coachId = coachId;
        this.subscriptionEnd = subscriptionEnd;
        this.schedule = schedule;
    }

    /* ===================== GETTERS ===================== */

    public String getCoachId() {
        return coachId;
    }

    public String getSubscriptionEnd() {
        return subscriptionEnd;
    }

    public String getSchedule() {
        return schedule;
    }

    /* ===================== SETTERS ===================== */

    public void setCoachId(String coachId) {
        this.coachId = coachId;
    }

    public void setSubscriptionEnd(String subscriptionEnd) {
        this.subscriptionEnd = subscriptionEnd;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    /* ===================== FILE ===================== */

    @Override
    public String toFileString() {
        return id + "," + username + "," + password + "," + name + "," + role + ","
                + coachId + "," + subscriptionEnd + "," + schedule;
    }
}
