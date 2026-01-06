package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.filehandler.FileHandler;
import healthclubsystem_final.models.Coach;

import javax.swing.*;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

public class ManageCoachesPanel extends JPanel {

    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    public ManageCoachesPanel() {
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

        btnAdd.addActionListener(e -> addCoach());
        btnEdit.addActionListener(e -> editCoach());
        btnDelete.addActionListener(e -> deleteCoach());
        btnSearch.addActionListener(e -> searchCoach());
    }

    /* ===================== LIST ===================== */

    private void loadList() {
        model.clear();
        for (Coach c : DataManager.loadCoaches()) {
            model.addElement(formatCoach(c));
        }
    }

    private String formatCoach(Coach c) {
        return c.getId() + " | " + c.getName();
    }

    /* ===================== ADD ===================== */

    private void addCoach() {
        JTextField nameF = new JTextField();
        JTextField userF = new JTextField();
        JTextField passF = new JTextField();

        Object[] msg = {
                "Name:", nameF,
                "Username:", userF,
                "Password:", passF
        };

        if (JOptionPane.showConfirmDialog(
                this, msg, "Add Coach", JOptionPane.OK_CANCEL_OPTION
        ) != JOptionPane.OK_OPTION) {
            return;
        }

        String id = "C" + System.currentTimeMillis();
        Coach c = new Coach(id, userF.getText(), passF.getText(), nameF.getText());

        FileHandler.appendToFile(DataManager.COACHES_FILE, c.toFileString());
        FileHandler.appendToFile(DataManager.USERS_FILE, c.toFileString());

        loadList();
    }

    /* ===================== EDIT ===================== */

    private void editCoach() {
        int idx = list.getSelectedIndex();
        if (idx == -1) return;

        List<Coach> coaches = DataManager.loadCoaches();
        Coach c = coaches.get(idx);

        JTextField nameF = new JTextField(c.getName());
        JTextField userF = new JTextField(c.getUsername());
        JTextField passF = new JTextField(c.getPassword());

        Object[] msg = {
                "Name:", nameF,
                "Username:", userF,
                "Password:", passF
        };

        if (JOptionPane.showConfirmDialog(
                this, msg, "Edit Coach", JOptionPane.OK_CANCEL_OPTION
        ) != JOptionPane.OK_OPTION) {
            return;
        }

        c.setName(nameF.getText());
        c.setUsername(userF.getText());
        c.setPassword(passF.getText());

        writeCoaches(coaches);
        updateUsers();
        loadList();
    }

    /* ===================== DELETE ===================== */

    private void deleteCoach() {
        int idx = list.getSelectedIndex();
        if (idx == -1) return;

        List<Coach> coaches = DataManager.loadCoaches();
        coaches.remove(idx);

        writeCoaches(coaches);
        updateUsers();
        loadList();
    }

    /* ===================== SEARCH ===================== */

    private void searchCoach() {
        String key = JOptionPane.showInputDialog(this, "Enter name or ID:");
        if (key == null) return;

        model.clear();
        for (Coach c : DataManager.loadCoaches()) {
            if (c.getName().contains(key) || c.getId().contains(key)) {
                model.addElement(formatCoach(c));
            }
        }
    }

    /* ===================== FILE HELPERS ===================== */

    private void writeCoaches(List<Coach> coaches) {
        List<String> out = new ArrayList<>();
        for (Coach c : coaches) {
            out.add(c.toFileString());
        }
        FileHandler.writeFile(DataManager.COACHES_FILE, out);
    }

    private void updateUsers() {
        List<String> users = FileHandler.readFile(DataManager.USERS_FILE);
        List<String> output = new ArrayList<>();

        for (String u : users) {
            if (!u.contains(",Coach")) {
                output.add(u);
            }
        }

        for (Coach c : DataManager.loadCoaches()) {
            output.add(c.toFileString());
        }

        FileHandler.writeFile(DataManager.USERS_FILE, output);
    }
}
