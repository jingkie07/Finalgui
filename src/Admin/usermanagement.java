/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

import Admin.Admindashboard;
import config.config;
import javax.swing.*;
 

/**
 *
 * @author Jingkie
 */
public class usermanagement extends javax.swing.JFrame {
  config cfg = new config();
  
    /**
     * Creates new form usermanagement
     */
public usermanagement() {
        initComponents();
        
// --- BUTTON STYLING START ---
javax.swing.JButton[] actionButtons = {jButton1, jButton2, jButton3, jButton4, jButton5};

for (javax.swing.JButton btn : actionButtons) {
    // Standard properties para sa tanang buttons
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn.setFocusPainted(false);
    btn.setBorderPainted(true);
    
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            if (btn == jButton3) { 
                // Pula para sa Delete (Warning color)
                btn.setBackground(new java.awt.Color(204, 0, 0));
            } else {
                // Orange para sa Add, Update, Back, ug Search
                btn.setBackground(new java.awt.Color(255, 153, 51));
            }
            btn.setForeground(java.awt.Color.WHITE);
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            if (btn == jButton3) {
                // Balik sa original Red sa Delete
                btn.setBackground(new java.awt.Color(255, 51, 0));
            } else {
                // Balik sa original Light Peach sa uban
                btn.setBackground(new java.awt.Color(255, 204, 153));
            }
            btn.setForeground(java.awt.Color.BLACK);
        }
    });
        loadUsers();

     
       
    }
}
  private void loadUsers() {
    // ORDER BY CASE: Admin = 1, Customer = 2. Dayon DESC sa ID para bag-o ang naa sa babaw.
    String sql = "SELECT name, email, u_id, phone, password, u_status, u_role "
               + "FROM tbl_user WHERE u_status != 'Inactive' "
               + "ORDER BY CASE u_role WHEN 'Admin' THEN 1 WHEN 'Customer' THEN 2 ELSE 3 END ASC, u_id DESC";
    
    cfg.displayData(sql, jTable1);
    setupTableDesign(); 
}

private void searchUser() {
    String keyword = txtSearch.getText().trim();
    if (keyword.isEmpty()) { loadUsers(); return; }

    String sql = "SELECT name, email, u_id, phone, password, u_status, u_role "
               + "FROM tbl_user "
               + "WHERE (name LIKE '%" + keyword + "%' OR email LIKE '%" + keyword + "%') "
               + "AND u_status != 'Inactive' "
               + "ORDER BY CASE u_role WHEN 'Admin' THEN 1 WHEN 'Customer' THEN 2 ELSE 3 END ASC, u_id DESC";

    cfg.displayData(sql, jTable1);
    setupTableDesign();
}

private void setupTableDesign() {
    // 1. Hide Password Column (Index 4)
    if (jTable1.getColumnCount() > 4) {
        jTable1.getColumnModel().getColumn(4).setMinWidth(0);
        jTable1.getColumnModel().getColumn(4).setMaxWidth(0);
        jTable1.getColumnModel().getColumn(4).setWidth(0);
    }

    // 2. Table Layout Settings
    jTable1.setShowGrid(false);
    jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
    jTable1.setRowHeight(35);
    
    // Header Styling
    jTable1.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
    jTable1.getTableHeader().setBackground(new java.awt.Color(245, 245, 245));

    // 3. COLORING LOGIC (Status ug Role ra ang naay color)
    jTable1.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Default: Itom ang agi sa tanan
            c.setForeground(java.awt.Color.BLACK);
            c.setFont(c.getFont().deriveFont(java.awt.Font.PLAIN));

            // Kuhaon nato ang Role (Col 6) ug Status (Col 5)
            String role = table.getValueAt(row, 6).toString();
            String status = table.getValueAt(row, 5).toString();

            // KINI PARA SA COLUMN SA STATUS (Index 5)
            if (column == 5) {
                if (status.equalsIgnoreCase("Active")) {
                    c.setForeground(new java.awt.Color(0, 102, 204)); // Blue para Active
                } else {
                    c.setForeground(new java.awt.Color(204, 0, 0)); // Red para sa uban
                }
            }

            // KINI PARA SA COLUMN SA ROLE (Index 6)
            if (column == 6) {
                if (role.equalsIgnoreCase("Admin")) {
                    c.setForeground(new java.awt.Color(0, 102, 51)); // Dark Green
                    c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD)); // Bold ang Admin
                } else {
                    c.setForeground(new java.awt.Color(204, 102, 0)); // Orange para Customer
                }
            }

            // Selection Background
            if (isSelected) {
                c.setBackground(new java.awt.Color(235, 235, 235)); 
                // Inig select, paneguroon nga maklaro gihapon ang text
                if (column != 5 && column != 6) c.setForeground(java.awt.Color.BLACK);
            } else {
                c.setBackground(java.awt.Color.WHITE);
            }
            
            return c;
        }
    });
}
private void deleteUser() {
    // 1. I-check kon naay napili nga row sa table
    int row = jTable1.getSelectedRow();

    if (row >= 0) {
        // Kuhaa ang ID sa user (Column 2 ang u_id sa imong code)
        Object userId = jTable1.getValueAt(row, 2); 
        String userName = jTable1.getValueAt(row, 0).toString(); // Name para sa message

        // 2. MAO NI ANG VALIDATION / CONFIRMATION POPUP
        int confirm = JOptionPane.showConfirmDialog(
            this, 
            "Do you want to delete " + userName + "?", // Ang pangutana
            "Confirm Deletion",                        // Title sa window
            JOptionPane.YES_NO_OPTION,                 // Button choices (Yes/No)
            JOptionPane.QUESTION_MESSAGE               // Icon type
        );

        // 3. Kon ni-pislit ang Admin og YES
        if (confirm == JOptionPane.YES_OPTION) {
            
            // I-update ang status ngadto sa Inactive para mawala sa view
            String sql = "UPDATE tbl_user SET u_status = 'Inactive' WHERE u_id = ?";
            
            // Gamita ang addRecord (kini ang method sa imong config nga naay params logic)
            cfg.addRecord(sql, userId); 

            JOptionPane.showMessageDialog(this, "User deleted successfully!");
            
            // I-refresh ang table para mawala na ang user sa listahan
            loadUsers(); 
        }
    } else {
        // Kon walay napili sa table
        JOptionPane.showMessageDialog(this, "Please select a user from the table first.", "Selection Required", JOptionPane.INFORMATION_MESSAGE);
    }
}
   /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 167, 390));

        jTable1.setAutoCreateRowSorter(true);
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 130, 540, 300));

        txtSearch.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 90, 190, 30));

        jButton5.setBackground(new java.awt.Color(255, 204, 153));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jButton5.setText("Search");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 90, -1, -1));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("USER TABLE");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, 262, 49));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1050, 70));

        jButton3.setBackground(new java.awt.Color(255, 51, 0));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("Delete User");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 220, -1, 35));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Add User");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 107, 36));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 300, 100, 39));

        jButton4.setBackground(new java.awt.Color(255, 204, 153));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 380, 107, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1048, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
int row = jTable1.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please choose in the table");
        return;
    }

    // Siguraduha nga sakto ang index base sa imong SELECT statement
    int id          = Integer.parseInt(jTable1.getValueAt(row, 2).toString());
    String name     = value(row, 0);
    String email    = value(row, 1);
    String phone    = value(row, 3);
    String password = value(row, 4); // Makuha gihapon bisan hidden ang column
    String status   = value(row, 5);
    String role     = value(row, 6);

    // I-pasa ang data sa editcustomer frame
    new editcustomer(id, name, email, phone, password, status, role).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       
    new Admindashboard().setVisible(true); // Open Admin Dashboard
    this.dispose(); // Close User Management window// TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        searchUser();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       deleteUser();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
     new addcustomer().setVisible(true);
    this.dispose(); // optional// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
       searchUser();
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchKeyReleased

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
    // 1. Tawgon ang Session instance
    main.Session sess = main.Session.getInstance();
    
    // 2. Susiha kon naay email (pasabot naka-login)
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        
        // 3. Security popup
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!", "Access Denied", javax.swing.JOptionPane.ERROR_MESSAGE);
        
        // 4. I-redirect sa Login page
        new main.Login().setVisible(true);
        
        // 5. I-close kining user management window
        this.dispose();
    } else {
        // 6. Siguraduha nga Admin ra ang naay katungod mo-manage sa users
        if (!sess.getU_role().trim().equalsIgnoreCase("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Admin Access Only!");
            new main.Login().setVisible(true);
            this.dispose();
        }
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(usermanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(usermanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(usermanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(usermanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new usermanagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables


    private void User() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

   private String value(int row, int col) {
    Object v = jTable1.getValueAt(row, col);
    return v == null ? "" : v.toString();
}
}
