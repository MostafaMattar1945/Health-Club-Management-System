package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.filehandler.FileHandler;
import healthclubsystem_final.models.Member;

import javax.swing.*;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

public class ManageMembersPanel extends JPanel {

    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    public ManageMembersPanel() {
        setLayout(new BorderLayout());
        initUI();
        loadList();
    }

    /* ===================== UI ===================== */

    private void initUI() {
        JPanel buttons = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");

        buttons.add(btnAdd);
        buttons.add(btnEdit);
        buttons.add(btnDelete);
        buttons.add(btnSearch);

        add(new JScrollPane(list), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addMember());
        btnEdit.addActionListener(e -> editMember());
        btnDelete.addActionListener(e -> deleteMember());
        btnSearch.addActionListener(e -> searchMember());
    }

    /* ===================== LIST ===================== */

    private void loadList() {
        model.clear();
        for (Member m : DataManager.loadMembers()) {
            model.addElement(formatMember(m));
        }
    }

    private String formatMember(Member m) {
        return m.getId()
                + " | " + m.getName()
                + " | Coach: " + m.getCoachId()
                + " | Exp: " + m.getSubscriptionEnd();
    }

    /* ===================== ADD ===================== */

    private void addMember() {
        JTextField nameF = new JTextField();
        JTextField userF = new JTextField();
        JTextField passF = new JTextField();
        JTextField coachF = new JTextField("None");
        JTextField expF = new JTextField("2025-12-31");
        JTextField scheduleF = new JTextField("No schedule yet");

        Object[] msg = {
                "Name:", nameF,
                "Username:", userF,
                "Password:", passF,
                "Coach ID:", coachF,
                "Subscription End:", expF,
                "Schedule:", scheduleF
        };

        if (JOptionPane.showConfirmDialog(
                this, msg, "Add Member", JOptionPane.OK_CANCEL_OPTION
        ) != JOptionPane.OK_OPTION) {
            return;
        }

        String id = "M" + System.currentTimeMillis();

        Member m = new Member(
                id,
                userF.getText(),
                passF.getText(),
                nameF.getText(),
                coachF.getText(),
                expF.getText(),
                scheduleF.getText()
        );

        FileHandler.appendToFile(DataManager.MEMBERS_FILE, m.toFileString());
        FileHandler.appendToFile(DataManager.USERS_FILE, m.toFileString());

        loadList();
    }

    /* ===================== EDIT ===================== */

    private void editMember() {
        int idx = list.getSelectedIndex();
        if (idx == -1) return;

        List<Member> members = DataManager.loadMembers();
        Member m = members.get(idx);

        JTextField nameF = new JTextField(m.getName());
        JTextField userF = new JTextField(m.getUsername());
        JTextField passF = new JTextField(m.getPassword());
        JTextField coachF = new JTextField(m.getCoachId());
        JTextField expF = new JTextField(m.getSubscriptionEnd());
        JTextField scheduleF = new JTextField(m.getSchedule());

        Object[] msg = {
                "Name:", nameF,
                "Username:", userF,
                "Password:", passF,
                "Coach ID:", coachF,
                "Subscription End:", expF,
                "Schedule:", scheduleF
        };

        if (JOptionPane.showConfirmDialog(
                this, msg, "Edit Member", JOptionPane.OK_CANCEL_OPTION
        ) != JOptionPane.OK_OPTION) {
            return;
        }

        m.setName(nameF.getText());
        m.setUsername(userF.getText());
        m.setPassword(passF.getText());
        m.setCoachId(coachF.getText());
        m.setSubscriptionEnd(expF.getText());
        m.setSchedule(scheduleF.getText());

        writeMembers(members);
        updateUsers();
        loadList();
    }

    /* ===================== DELETE ===================== */

    private void deleteMember() {
        int idx = list.getSelectedIndex();
        if (idx == -1) return;

        List<Member> members = DataManager.loadMembers();
        members.remove(idx);

        writeMembers(members);
        updateUsers();
        loadList();
    }

    /* ===================== SEARCH ===================== */

    private void searchMember() {
        String key = JOptionPane.showInputDialog(this, "Enter name or ID:");
        if (key == null) return;

        model.clear();
        for (Member m : DataManager.loadMembers()) {
            if (m.getName().contains(key) || m.getId().contains(key)) {
                model.addElement(formatMember(m));
            }
        }
    }

    /* ===================== FILE HELPERS ===================== */

    private void writeMembers(List<Member> members) {
        List<String> out = new ArrayList<>();
        for (Member m : members) {
            out.add(m.toFileString());
        }
        FileHandler.writeFile(DataManager.MEMBERS_FILE, out);
    }

    private void updateUsers() {
        List<String> users = FileHandler.readFile(DataManager.USERS_FILE);
        List<String> output = new ArrayList<>();

        for (String u : users) {
            if (!u.contains(",Member")) {
                output.add(u);
            }
        }

        for (Member m : DataManager.loadMembers()) {
            output.add(m.toFileString());
        }

        FileHandler.writeFile(DataManager.USERS_FILE, output);
    }
}
