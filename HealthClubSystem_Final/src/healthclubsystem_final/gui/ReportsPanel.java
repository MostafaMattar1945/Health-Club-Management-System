package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.models.Member;

import javax.swing.*;
import java.awt.BorderLayout;

public class ReportsPanel extends JPanel {

    private final JTextArea area = new JTextArea();

    public ReportsPanel() {
        setLayout(new BorderLayout());
        initUI();
    }

    /* ===================== UI ===================== */

    private void initUI() {
        JButton btnAll = new JButton("List All Members");
        JButton btnExpired = new JButton("Members with Expired Subscription");

        JPanel top = new JPanel();
        top.add(btnAll);
        top.add(btnExpired);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        btnAll.addActionListener(e -> listAllMembers());
        btnExpired.addActionListener(e -> listExpiredMembers());
    }

    /* ===================== REPORTS ===================== */

    private void listAllMembers() {
        StringBuilder sb = new StringBuilder();

        for (Member m : DataManager.loadMembers()) {
            sb.append(m.toFileString()).append("\n");
        }

        area.setText(sb.toString());
    }

    private void listExpiredMembers() {
        StringBuilder sb = new StringBuilder();

        
        String today = "2025-01-01";

        for (Member m : DataManager.loadMembers()) {
            if (m.getSubscriptionEnd().compareTo(today) < 0) {
                sb.append("EXPIRED → ")
                  .append(m.toFileString())
                  .append("\n");
            }
        }

        area.setText(sb.toString());
    }
}
