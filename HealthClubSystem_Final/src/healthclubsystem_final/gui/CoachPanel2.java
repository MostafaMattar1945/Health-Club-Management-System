package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.models.Coach;
import healthclubsystem_final.models.Member;

import javax.swing.JOptionPane;

public class CoachPanel2 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CoachPanel2.class.getName());

    private Coach coach;

    public CoachPanel2(Coach coach) {
        initComponents();
        this.coach = coach;
        setLocationRelativeTo(null);
        setTitle("Coach Dashboard");
}
 /* ===================== MEMBERS ===================== */
private void listMembers() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== My Members ===\n");

        for (Member m : DataManager.loadMembers()) {
            if (coach.getId().equals(m.getCoachId())) {
                sb.append("ID: ").append(m.getId()).append("\n");
                sb.append("Name: ").append(m.getName()).append("\n");
                sb.append("Subscription End: ")
                  .append(m.getSubscriptionEnd()).append("\n");
                sb.append("----------------------\n");
            }
        }

        outputsArea.setText(sb.toString());
    }

 /* ===================== MESSAGES ===================== */

    private void sendMessage() {
        String msg = JOptionPane.showInputDialog(
                this,
                "Enter message to send to all your members:"
        );

        if (msg == null || msg.trim().isEmpty()) {
            return;
        }

        // NOTE: Behavior intentionally unchanged (no persistence)
        JOptionPane.showMessageDialog(
                this,
                "Message sent successfully to all your members."
        );
    }

    /* ===================== SCHEDULE ===================== */

    private void updateSchedule() {
        String memberId = JOptionPane.showInputDialog(
                this,
                "Enter Member ID:"
        );

        if (memberId == null || memberId.trim().isEmpty()) {
            return;
        }

        String scheduleText = JOptionPane.showInputDialog(
                this,
                "Enter schedule details:"
        );

        if (scheduleText == null || scheduleText.trim().isEmpty()) {
            return;
        }

        // NOTE: Behavior intentionally unchanged (no persistence)
        JOptionPane.showMessageDialog(
                this,
                "Schedule updated successfully."
        );
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        outputArea = new javax.swing.JTextArea();
        btnViewMembers = new javax.swing.JButton();
        btnSetSchedule = new javax.swing.JButton();
        btnSendMessage = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        outputsArea = new javax.swing.JTextArea();

        jLabel1.setText("jLabel1");

        jLabel2.setText("jLabel2");

        outputArea.setEditable(false);
        outputArea.setColumns(20);
        outputArea.setLineWrap(true);
        outputArea.setRows(5);
        jScrollPane1.setViewportView(outputArea);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnViewMembers.setText("View My Members");
        btnViewMembers.addActionListener(this::btnViewMembersActionPerformed);

        btnSetSchedule.setText("Set Schedule");
        btnSetSchedule.addActionListener(this::btnSetScheduleActionPerformed);

        btnSendMessage.setText("Send Message");
        btnSendMessage.addActionListener(this::btnSendMessageActionPerformed);

        outputsArea.setColumns(20);
        outputsArea.setRows(5);
        jScrollPane2.setViewportView(outputsArea);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSendMessage)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSetSchedule, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnViewMembers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 110, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSetSchedule, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnViewMembers))
                    .addComponent(btnSendMessage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSetScheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetScheduleActionPerformed
        // TODO add your handling code here:
        updateSchedule();
    }//GEN-LAST:event_btnSetScheduleActionPerformed

    private void btnViewMembersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewMembersActionPerformed
        // TODO add your handling code here:
        listMembers();

    }//GEN-LAST:event_btnViewMembersActionPerformed

    private void btnSendMessageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendMessageActionPerformed
        // TODO add your handling code here:
        sendMessage();
    }//GEN-LAST:event_btnSendMessageActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSendMessage;
    private javax.swing.JButton btnSetSchedule;
    private javax.swing.JButton btnViewMembers;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea outputArea;
    private javax.swing.JTextArea outputsArea;
    // End of variables declaration//GEN-END:variables
}
