package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.models.Member;

import javax.swing.JOptionPane;
import java.util.List;

public class MemberPanel2 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MemberPanel2.class.getName());

    private Member member;

    public MemberPanel2(Member member) {
        initComponents();
        this.member = member;
        setLocationRelativeTo(null);
        setTitle("Member Dashboard");
        loadInfo();
}
/* ===================== INFO ===================== */

    private void loadInfo() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== My Information ===\n");
        sb.append("ID: ").append(member.getId()).append("\n");
        sb.append("Name: ").append(member.getName()).append("\n");
        sb.append("Coach ID: ").append(member.getCoachId()).append("\n");
        sb.append("Subscription End: ")
          .append(member.getSubscriptionEnd())
          .append("\n");

        infoArea2.setText(sb.toString());
    }

    /* ===================== UPDATE ===================== */

    private void updateInfo() {
        String newName = JOptionPane.showInputDialog(
                this,
                "Enter new name:",
                member.getName()
        );

        if (newName == null || newName.trim().isEmpty()) {
            return;
        }

        List<Member> members = DataManager.loadMembers();

        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                m.setName(newName);
                member = m;
                break;
            }
        }


        JOptionPane.showMessageDialog(
                this,
                "Information updated successfully."
        );

        loadInfo();
    }

    /* ===================== LOGOUT ===================== */

    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        infoArea2 = new javax.swing.JTextArea();
        btnUpdate = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        infoArea2.setEditable(false);
        infoArea2.setColumns(20);
        infoArea2.setLineWrap(true);
        infoArea2.setRows(5);
        jScrollPane1.setViewportView(infoArea2);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        btnUpdate.setText("Update Info");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, java.awt.BorderLayout.PAGE_START);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        getContentPane().add(btnLogout, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
            updateInfo();

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
                logout();


    }//GEN-LAST:event_btnLogoutActionPerformed

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JTextArea infoArea2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
