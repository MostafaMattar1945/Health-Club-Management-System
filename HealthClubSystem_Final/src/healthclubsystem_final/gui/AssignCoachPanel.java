package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.filehandler.FileHandler;
import healthclubsystem_final.models.Coach;
import healthclubsystem_final.models.Member;

import javax.swing.*;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

public class AssignCoachPanel extends JPanel {

    private final JComboBox<String> membersBox = new JComboBox<>();
    private final JComboBox<String> coachesBox = new JComboBox<>();

    public AssignCoachPanel() {
        setLayout(new GridLayout(5, 1));
        initUI();
        loadMembers();
        loadCoaches();
    }

    /* ===================== UI ===================== */

    private void initUI() {
        JButton assignBtn = new JButton("Assign Coach");

        add(new JLabel("Select Member:"));
        add(membersBox);
        add(new JLabel("Select Coach:"));
        add(coachesBox);
        add(assignBtn);

        assignBtn.addActionListener(e -> assignCoach());
    }

    /* ===================== LOAD DATA ===================== */

    private void loadMembers() {
        membersBox.removeAllItems();
        for (Member m : DataManager.loadMembers()) {
            membersBox.addItem(formatMember(m));
        }
    }

    private void loadCoaches() {
        coachesBox.removeAllItems();
        for (Coach c : DataManager.loadCoaches()) {
            coachesBox.addItem(formatCoach(c));
        }
    }

    private String formatMember(Member m) {
        return m.getId() + " | " + m.getName();
    }

    private String formatCoach(Coach c) {
        return c.getId() + " | " + c.getName();
    }

    /* ===================== ASSIGN ===================== */

    private void assignCoach() {
        int memberIndex = membersBox.getSelectedIndex();
        int coachIndex = coachesBox.getSelectedIndex();

        if (memberIndex == -1 || coachIndex == -1) {
            return;
        }

        List<Member> members = DataManager.loadMembers();
        List<Coach> coaches = DataManager.loadCoaches();

        Member member = members.get(memberIndex);
        Coach coach = coaches.get(coachIndex);

        member.setCoachId(coach.getId());

        writeMembers(members);

        JOptionPane.showMessageDialog(
                this,
                "Coach assigned successfully!"
        );
    }

    /* ===================== FILE HELPERS ===================== */

    private void writeMembers(List<Member> members) {
        List<String> out = new ArrayList<>();
        for (Member m : members) {
            out.add(m.toFileString());
        }
        FileHandler.writeFile("data/members.txt", out);
    }
}
