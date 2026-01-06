package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.models.Member;

import javax.swing.*;
import java.awt.BorderLayout;

public class BillingPanel extends JPanel {

    private final JTextArea area = new JTextArea();

    public BillingPanel() {
        setLayout(new BorderLayout());
        initUI();
    }

    /* ===================== UI ===================== */

    private void initUI() {
        JButton generateBtn = new JButton("Generate Billing");
         JButton LogoutBtn = new JButton("Log out");

        add(generateBtn, BorderLayout.NORTH);
        add(LogoutBtn, BorderLayout.SOUTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        generateBtn.addActionListener(e -> generateBilling());
        LogoutBtn.addActionListener(e -> logout());
    }

    /* ===================== BILLING ===================== */

    private void generateBilling() {
        StringBuilder sb = new StringBuilder();

        for (Member m : DataManager.loadMembers()) {
            sb.append(m.getId())
              .append(" | ")
              .append(m.getName())
              .append(" | Subscription Ends: ")
              .append(m.getSubscriptionEnd())
              .append("\n");
        }

        area.setText(sb.toString());
    }
    private void logout(){
    
       
        new LoginFrame().setVisible(true);
        
         
        
    }    
    
}
