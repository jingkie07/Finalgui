/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

import config.config;
import javax.swing.JOptionPane;

/**
 *
 * @author Jingkie
 */
public class Bookings extends javax.swing.JFrame {

    /**
     * Creates new form Bookings
     */
    public Bookings() {
        initComponents();
        tbl_rentals_admin.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // 1. DEFAULT STYLE: Itom ang agi sa tanan ug naay padding
            c.setForeground(java.awt.Color.BLACK);
            c.setFont(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 12));
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));

            try {
                // 2. STATUS COLUMN RA ANG COLORAN (Index 6)
                if (column == 6 && value != null) {
                    String status = value.toString();
                    if (status.equalsIgnoreCase("Approved")) {
                        c.setForeground(new java.awt.Color(0, 102, 51)); // Green
                        c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
                    } else if (status.equalsIgnoreCase("Cancelled")) {
                        c.setForeground(new java.awt.Color(204, 0, 0)); // Red
                    } else if (status.equalsIgnoreCase("Pending")) {
                        c.setForeground(new java.awt.Color(204, 102, 0)); // Orange
                        c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
                    }
                }
            } catch (Exception e) {
                // Kon naay error, magpabiling black (gi-handle na sa step 1)
            }

            // 3. Selection Background (Kon gi-select ang row)
            if (isSelected) {
                c.setBackground(new java.awt.Color(235, 235, 235)); 
                // Siguroha nga dili "manakod" ang color sa status sa ubang columns inig select
                if (column != 6) c.setForeground(java.awt.Color.BLACK);
            } else {
                c.setBackground(java.awt.Color.WHITE);
            }
            
            return c;
        }
    });

    // Hover effects logic remains the same...
    displayRentals();
        
    }
public void displayRentals() {
    config cfg = new config();
    // Gidugangan og ORDER BY CASE sa tumoy
    String sql = "SELECT r.r_id AS 'ID', u.name AS 'Customer', c.car_name AS 'Car', "
               + "r.start_date AS 'Start', r.end_date AS 'End', r.total_fee AS 'Fee', "
               + "r.r_status AS 'Status', r.car_id AS 'CarID' "
               + "FROM tbl_rentals r "
               + "LEFT JOIN tbl_user u ON r.u_id = u.u_id "
               + "LEFT JOIN tbl_cars c ON r.car_id = c.car_id "
               + "ORDER BY CASE "
               + "  WHEN r.r_status = 'Pending' THEN 1 "
               + "  WHEN r.r_status = 'Approved' THEN 2 "
               + "  WHEN r.r_status = 'Cancelled' THEN 3 "
               + "  ELSE 4 END ASC, r.r_id DESC"; // I-sort sab ang ID para ang pinaka-bag-o naa sa taas
    
    cfg.displayData(sql, tbl_rentals_admin);
    
    if (tbl_rentals_admin.getColumnCount() > 7) {
        tbl_rentals_admin.getColumnModel().getColumn(7).setMinWidth(0);
        tbl_rentals_admin.getColumnModel().getColumn(7).setMaxWidth(0);
        tbl_rentals_admin.getColumnModel().getColumn(7).setPreferredWidth(0);
    }
    tbl_rentals_admin.setRowHeight(30);
}
public void searchData() {
    String searchTxt = jTextField1.getText();
    config cfg = new config();
    
    String sql = "SELECT r.r_id AS 'ID', u.name AS 'Customer', c.car_name AS 'Car', "
               + "r.start_date AS 'Start', r.end_date AS 'End', r.total_fee AS 'Fee', "
               + "r.r_status AS 'Status', r.car_id AS 'CarID' "
               + "FROM tbl_rentals r "
               + "LEFT JOIN tbl_user u ON r.u_id = u.u_id "
               + "LEFT JOIN tbl_cars c ON r.car_id = c.car_id "
               + "WHERE u.name LIKE '%" + searchTxt + "%' "
               + "OR c.car_name LIKE '%" + searchTxt + "%' "
               + "OR r.r_status LIKE '%" + searchTxt + "%' "
               + "ORDER BY CASE "
               + "  WHEN r.r_status = 'Pending' THEN 1 "
               + "  WHEN r.r_status = 'Approved' THEN 2 "
               + "  WHEN r.r_status = 'Cancelled' THEN 3 "
               + "  ELSE 4 END ASC";
    
    cfg.displayData(sql, tbl_rentals_admin);
    
    if (tbl_rentals_admin.getColumnCount() > 7) {
        tbl_rentals_admin.getColumnModel().getColumn(7).setMinWidth(0);
        tbl_rentals_admin.getColumnModel().getColumn(7).setMaxWidth(0);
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
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_rentals_admin = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 140, 360));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("BOOKINGS");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 30, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1020, 100));

        tbl_rentals_admin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbl_rentals_admin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_rentals_adminMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_rentals_admin);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, 540, 230));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Confirm");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 190, 100, 40));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Cancel");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, 100, 40));

        jButton3.setBackground(new java.awt.Color(255, 204, 153));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("Back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 330, 100, 40));

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 120, 170, 30));

        jButton4.setBackground(new java.awt.Color(255, 204, 153));
        jButton4.setText("Search");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 120, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 878, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 int row = tbl_rentals_admin.getSelectedRow(); 
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Please select a booking to approve!");
        return; 
    }

    // Check sa Status: Dapat 'Pending' ra ang ma-approve
    String currentStatus = tbl_rentals_admin.getValueAt(row, 6).toString();
    if (!currentStatus.equalsIgnoreCase("Pending")) {
        JOptionPane.showMessageDialog(this, "Only 'Pending' bookings can be approved. This booking is already " + currentStatus + ".");
        return;
    }

    config cfg = new config();
    try {
        String r_id = tbl_rentals_admin.getValueAt(row, 0).toString();
        String c_id = tbl_rentals_admin.getValueAt(row, 7).toString();

        cfg.updateData("UPDATE tbl_rentals SET r_status = 'Approved' WHERE r_id = '" + r_id + "'");
        cfg.updateData("UPDATE tbl_cars SET status = 'Not Available' WHERE car_id = '" + c_id + "'");

        JOptionPane.showMessageDialog(this, "Booking Approved!");
        displayRentals(); 

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
  int rowIndex = tbl_rentals_admin.getSelectedRow();
    
    if (rowIndex < 0) {
        JOptionPane.showMessageDialog(this, "Please select a booking first!");
        return;
    }

    // Check sa Status: Dapat 'Pending' ra ang ma-cancel
    String currentStatus = tbl_rentals_admin.getValueAt(rowIndex, 6).toString();
    if (!currentStatus.equalsIgnoreCase("Pending")) {
        JOptionPane.showMessageDialog(this, "You cannot cancel an '" + currentStatus + "' booking!");
        return;
    }

    int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this pending booking?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
    
    if (response == JOptionPane.YES_OPTION) {
        String id = tbl_rentals_admin.getValueAt(rowIndex, 0).toString();
        config cfg = new config();
        
        // I-cancel ang rental
        cfg.executeSQL("UPDATE tbl_rentals SET r_status = 'Cancelled' WHERE r_id = '" + id + "'");
        
        // I-available balik ang car
        String sqlUpdateCar = "UPDATE tbl_cars SET status = 'Available' WHERE car_id = "
                            + "(SELECT car_id FROM tbl_rentals WHERE r_id = '" + id + "')";
        cfg.executeSQL(sqlUpdateCar);
        
        JOptionPane.showMessageDialog(this, "Booking Cancelled successfully!");
        displayRentals(); 
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       
        new Admindashboard().setVisible(true);
    this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
      main.Session sess = main.Session.getInstance();
    
    // Susiha kon ang session wala pay sulod (null or empty)
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!");
        
        // Balik sa Login window
        new main.Login().setVisible(true);
        
        // I-close kining Dashboard
        this.dispose();
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
    searchData(); // Mo search samtang nag-type ka
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
     searchData(); // Mao ra ni ang sulod, mo gana na na siya
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tbl_rentals_adminMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_rentals_adminMouseClicked
   
    }//GEN-LAST:event_tbl_rentals_adminMouseClicked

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
            java.util.logging.Logger.getLogger(Bookings.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Bookings.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Bookings.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Bookings.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Bookings().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tbl_rentals_admin;
    // End of variables declaration//GEN-END:variables
}
