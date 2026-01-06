
package healthclubsystem_final.gui;

import healthclubsystem_final.filehandler.DataManager;
import healthclubsystem_final.models.Admin;
import healthclubsystem_final.models.Coach;
import healthclubsystem_final.models.Member;
import healthclubsystem_final.models.User;

import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class LoginFrame extends JFrame {
    
     private static final Logger LOGGER =
            Logger.getLogger(LoginFrame.class.getName());

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l1 = new javax.swing.JLabel();
        l2 = new javax.swing.JLabel();
        t2 = new javax.swing.JPasswordField();
        t1 = new javax.swing.JTextField();
        login = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        l1.setText("Username: ");

        l2.setText("Password: ");

        login.setText("Login");
        login.addActionListener(this::loginActionPerformed);
        login.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                loginKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(l1, javax.swing.GroupLayout.DEFAULT_SIZE, 67, Short.MAX_VALUE)
                    .addComponent(l2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(login)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(t1, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                        .addComponent(t2)))
                .addContainerGap(197, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(t2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l1)
                            .addComponent(t1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(79, 79, 79)
                        .addComponent(l2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addComponent(login)
                .addGap(49, 49, 49))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    /* ===================== LOGIN ACTION ===================== */

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
       User user = authenticateUser();
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid login");
            return;
        }

        dispose();
        checkNotifications(user);
        openUserDashboard(user);
    }//GEN-LAST:event_loginActionPerformed

    
    private User authenticateUser() {
        String username = t1.getText();
        String password = new String(t2.getPassword());
        return DataManager.login(username, password);
    }
     /* ===================== ROUTING ===================== */
    
     private void openUserDashboard(User user) {
        switch (user.getRole()) {
            case "Admin":
                new AdminPanel2((Admin) user).setVisible(true);
                break;

            case "Coach":
                new CoachPanel2((Coach) user).setVisible(true);
                break;

            case "Member":
                new MemberPanel2((Member) user).setVisible(true);
                break;

            default:
                JOptionPane.showMessageDialog(this, "Unknown user role");
        }
    }
     
         /* ===================== NOTIFICATIONS ===================== */
         private void checkNotifications(User user) {
        if (!(user instanceof Member)) {
            return;
        }

        Member member = (Member) user;

        
        String today = "2026-01-01";

        if (member.getSubscriptionEnd().compareTo(today) < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your subscription has expired!\nPlease renew soon.",
                    "Subscription Expired",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
    
    private void loginKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_loginKeyPressed
        
    }//GEN-LAST:event_loginKeyPressed

    
   
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel l1;
    private javax.swing.JLabel l2;
    private javax.swing.JButton login;
    private javax.swing.JTextField t1;
    private javax.swing.JPasswordField t2;
    // End of variables declaration//GEN-END:variables
}
