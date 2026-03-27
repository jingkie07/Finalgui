/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Users;

import config.config;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import main.Session;
import java.awt.Image;
import javax.swing.ImageIcon;

/**
 *
 * @author Jingkie
 */
public class returncar extends javax.swing.JFrame {
config cfg = new config();
    /**
     * Creates new form returncar
     */
    public returncar() {
        initComponents();
        // --- BUTTON STYLING (Buttons ra gyud ang usbon) ---
    javax.swing.JButton[] actionButtons = {btn_submit_return, btn_back};

    for (javax.swing.JButton btn : actionButtons) {
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        // Tangtangon ang karaan nga border para flat tan-awon
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 15, 5, 15));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btn == btn_back) { // Back Button (Red)
                    btn.setBackground(new java.awt.Color(204, 0, 0));
                } else { // Return Button (Orange)
                    btn.setBackground(new java.awt.Color(255, 153, 51));
                }
                btn.setForeground(java.awt.Color.WHITE);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                // Mobalik sa default light orange (255,204,153)
                btn.setBackground(new java.awt.Color(255, 204, 153));
                btn.setForeground(java.awt.Color.BLACK);
            }
        });
    }
         loadTable();
         setupTableDesign();
         
    }
         
         

public void loadTable() {
    main.Session sess = main.Session.getInstance();
    int userId = sess.getId(); 
    
    // SQL: Gi-apil ang c.image_path sa SELECT (Column Index 4)
    String sql = "SELECT r.r_id AS 'Booking ID', "
               + "c.car_name AS 'Car Name', "
               + "r.start_date AS 'Date Rented', "
               + "r.r_status AS 'Status', "
               + "c.image_path AS 'Image' " // NADUGANG NI
               + "FROM tbl_rentals r "
               + "JOIN tbl_cars c ON r.car_id = c.car_id "
               + "WHERE r.u_id = '" + userId + "' AND r.r_status = 'Approved'"; 
               
    cfg.displayData(sql, tbl_user_return);
    
    // SETUP HUMAN SA PAG-LOAD
    tbl_user_return.setRowHeight(60); // Tas-on ang row para sa picture
    setupTableDesign();
    setImageColumn(tbl_user_return, 4); // Column index 4 ang naay 'Image'
}
private void setupTableDesign() {
    tbl_user_return.setShowGrid(false);
    tbl_user_return.setIntercellSpacing(new java.awt.Dimension(0, 0));
    
    tbl_user_return.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
    tbl_user_return.getTableHeader().setBackground(new java.awt.Color(245, 245, 245));

    tbl_user_return.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 12));

            if (isSelected) {
                c.setBackground(new java.awt.Color(255, 229, 204));
                c.setForeground(java.awt.Color.BLACK);
            } else {
                c.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(252, 252, 252));
                c.setForeground(java.awt.Color.BLACK);
            }

            // Highlighting Status (Column 3)
            if (column == 3) {
                c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
                c.setForeground(new java.awt.Color(0, 102, 204)); 
            }
            return c;
        }
    });
}
private void setImageColumn(javax.swing.JTable table, int columnIndex) {
    table.getColumnModel().getColumn(columnIndex).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            javax.swing.JLabel label = new javax.swing.JLabel();
            label.setHorizontalAlignment(javax.swing.JLabel.CENTER);
            
            if (value != null && !value.toString().isEmpty()) {
                try {
                    ImageIcon icon = new ImageIcon(value.toString());
                    Image img = icon.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(img));
                } catch (Exception e) {
                    label.setText("No Image");
                }
            }
            
            // Maintenance sa background color para nindot tan-awon
            if (isSelected) {
                label.setOpaque(true);
                label.setBackground(new java.awt.Color(255, 229, 204));
            } else {
                label.setOpaque(true);
                label.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(252, 252, 252));
            }
            return label;
        }
    });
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
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_user_return = new javax.swing.JTable();
        btn_submit_return = new javax.swing.JButton();
        btn_back = new javax.swing.JButton();
        lbl_image = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("RETURN A CAR");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 100));

        jPanel3.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 120, 360));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbl_user_return.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbl_user_return.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_user_returnMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_user_return);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 630, 280));

        btn_submit_return.setBackground(new java.awt.Color(255, 204, 153));
        btn_submit_return.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_submit_return.setText("Return");
        btn_submit_return.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_submit_returnActionPerformed(evt);
            }
        });
        jPanel4.add(btn_submit_return, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 280, 90, 40));

        btn_back.setBackground(new java.awt.Color(255, 204, 153));
        btn_back.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_back.setText("Back");
        btn_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_backActionPerformed(evt);
            }
        });
        jPanel4.add(btn_back, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 280, 90, 40));
        jPanel4.add(lbl_image, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 80, 230, 170));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, 980, 360));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_backActionPerformed
       new Userdashboard().setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_backActionPerformed

    private void btn_submit_returnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_submit_returnActionPerformed
       int row = tbl_user_return.getSelectedRow();
    
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Please select a booking to return!");
        return;
    }

    try {
        String rentalID = tbl_user_return.getValueAt(row, 0).toString();
        String sql = "UPDATE tbl_rentals SET r_status = 'Pending Return' WHERE r_id = '" + rentalID + "'";
        
        cfg.updateData(sql); 
        
        JOptionPane.showMessageDialog(this, "Return Request Sent! Please wait for Admin approval.");
        loadTable(); // Para mawala na siya sa listahan kay 'Pending Return' naman ang status
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }    
    
// TODO add your handling code here:
    }//GEN-LAST:event_btn_submit_returnActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
     // 1. Susiha ang Session
    main.Session sess = main.Session.getInstance();
    
    // 2. Kon wala naka-login, i-itsa sa Login page
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first to process car returns!", "Access Denied", javax.swing.JOptionPane.ERROR_MESSAGE);
        new main.Login().setVisible(true);
        this.dispose();
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void tbl_user_returnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_user_returnMouseClicked
       int rowIndex = tbl_user_return.getSelectedRow();
    
    if (rowIndex < 0) return;

    String rentalID = tbl_user_return.getValueAt(rowIndex, 0).toString();

    try {
        String query = "SELECT c.image_path FROM tbl_rentals r "
                     + "JOIN tbl_cars c ON r.car_id = c.car_id "
                     + "WHERE r.r_id = '" + rentalID + "'";
        
        java.sql.ResultSet rs = cfg.getData(query);
        
        if (rs.next()) {
            String path = rs.getString(1); 
            
            if (path != null && !path.isEmpty()) {
                ImageIcon icon = new ImageIcon(path);
                
                // Siguroha nga ang lbl_image (JLabel) naay width ug height
                int width = lbl_image.getWidth() > 0 ? lbl_image.getWidth() : 250;
                int height = lbl_image.getHeight() > 0 ? lbl_image.getHeight() : 190;
                
                Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                lbl_image.setIcon(new ImageIcon(img));
                lbl_image.setText(""); 
            } else {
                lbl_image.setIcon(null);
                lbl_image.setText("No Image Path Found");
            }
        }
    } catch (Exception e) {
        System.out.println("Image Error: " + e.getMessage());
    }
// TODO add your handling code here:
    }//GEN-LAST:event_tbl_user_returnMouseClicked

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
            java.util.logging.Logger.getLogger(returncar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(returncar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(returncar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(returncar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new returncar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_submit_return;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_image;
    private javax.swing.JTable tbl_user_return;
    // End of variables declaration//GEN-END:variables

}
