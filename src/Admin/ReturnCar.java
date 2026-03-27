/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableCellRenderer;


/**
 *
 * @author USER34
 */
public class ReturnCar extends javax.swing.JFrame {
config.config cfg = new config.config();
    /**
     * Creates new form ReturnCar
     */
    public ReturnCar() {
        initComponents();
        // 1. Button Styling & Hover Animation
        javax.swing.JButton[] actionButtons = {btn_return, jButton1};
        for (javax.swing.JButton btn : actionButtons) {
            btn.setFocusPainted(false);
            btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(255, 153, 51)); // Darker Orange
                }
                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(255, 204, 153)); // Default Peach
                }
            });
        }

        // 2. Table Click Listener para sa Image Preview sa jLabel2
        tbl_rented.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tbl_rented.getSelectedRow();
                if (row != -1) {
                    // Index 6 ang image_path sa SELECT statement sa loadTable()
                    Object imgPath = tbl_rented.getValueAt(row, 6);
                    if (imgPath != null) {
                        displayPreview(imgPath.toString());
                    }
                }
            }
        });

        // Initial Layout Settings
        btn_return.setFont(new Font("SansSerif", Font.BOLD, 14));
        tbl_rented.setSelectionBackground(new Color(255, 229, 204));
        tbl_rented.setSelectionForeground(Color.BLACK);

        loadTable();
    }
 public void loadTable() {
    // I-arrange nato: Una ang 'Pending Return', sunod ang 'Returned'
    String sql = "SELECT r.r_id, u.name, c.car_name, r.r_status, c.car_id, r.end_date, c.image_path "
               + "FROM tbl_rentals r "
               + "JOIN tbl_user u ON r.u_id = u.u_id "
               + "JOIN tbl_cars c ON r.car_id = c.car_id "
               + "ORDER BY CASE WHEN r.r_status = 'Pending Return' THEN 1 "
               + "             WHEN r.r_status = 'Returned' THEN 2 "
               + "             ELSE 3 END, r.r_id DESC"; 

    cfg.displayData(sql, tbl_rented);
    
    tbl_rented.setRowHeight(60); 
    setupTableDesign(); 
    setImageColumn(tbl_rented, 6); 
}
    // Method para i-display ang dako nga picture sa jLabel2 (Preview Box)
    private void displayPreview(String path) {
        try {
            ImageIcon icon = new ImageIcon(path);
            // I-scale ang picture base sa size sa imong jLabel2 (170x200)
            Image img = icon.getImage().getScaledInstance(jLabel2.getWidth(), jLabel2.getHeight(), Image.SCALE_SMOOTH);
            jLabel2.setIcon(new ImageIcon(img));
            jLabel2.setText(""); 
        } catch (Exception e) {
            jLabel2.setIcon(null);
            jLabel2.setText("No Image Found");
        }
    }

    // Renderer para sa gamay nga hulagway sa sulod sa JTable
    private void setImageColumn(javax.swing.JTable table, int columnIndex) {
        table.getColumnModel().getColumn(columnIndex).setCellRenderer(new DefaultTableCellRenderer() {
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
                
                if (isSelected) {
                    label.setOpaque(true);
                    label.setBackground(new Color(255, 229, 204));
                } else {
                    label.setOpaque(true);
                    label.setBackground(Color.WHITE);
                }
                return label;
            }
        });
    }

    private void setupTableDesign() {
        tbl_rented.setShowGrid(false);
        tbl_rented.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tbl_rented.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tbl_rented.getTableHeader().setReorderingAllowed(false);

        tbl_rented.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));

                if (isSelected) {
                    c.setBackground(new Color(255, 229, 204));
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 250, 250));
                    c.setForeground(Color.BLACK);
                }

                if (column == 5) { // End Date Highlight
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                    c.setForeground(new Color(0, 51, 153));
                }

                // Usbon ang Header Text sa Column 6
                if (tbl_rented.getColumnCount() > 6) {
                    tbl_rented.getColumnModel().getColumn(6).setHeaderValue("Unit Preview");
                }
                return c;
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
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_rented = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_return = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbl_rented.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbl_rented);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, 600, 270));

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 120, 360));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("Return Cars");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(306, 34, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 110));

        btn_return.setBackground(new java.awt.Color(255, 204, 153));
        btn_return.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_return.setText("Return");
        btn_return.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_returnActionPerformed(evt);
            }
        });
        jPanel1.add(btn_return, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 80, 40));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 320, 80, 40));
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 180, 170, 200));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 0, 1090, 440));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_returnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_returnActionPerformed
 int row = tbl_rented.getSelectedRow();
    
    if(row == -1){
        JOptionPane.showMessageDialog(this, "please select from the table!");
        return;
    }

    String r_id = tbl_rented.getValueAt(row, 0).toString();
    String status = tbl_rented.getValueAt(row, 3).toString();
    String c_id = tbl_rented.getValueAt(row, 4).toString();

    // 1. Check kon 'Returned' na ba (Dili na pwede ma-approve og balik)
    if(status.equalsIgnoreCase("Returned")){
        JOptionPane.showMessageDialog(this, "   t   his transaction is done (Already Returned/Approved).", "History Only", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    // 2. Approval Process
    int confirm = JOptionPane.showConfirmDialog(this, 
        "approve to return this car (ID: " + c_id + ")?", 
        "Confirm Approval", JOptionPane.YES_NO_OPTION);
    
    if(confirm == JOptionPane.YES_OPTION){
        try {
            // A. I-update ang rental status
            cfg.updateData("UPDATE tbl_rentals SET r_status = 'Returned' WHERE r_id = " + r_id);
            
            // B. I-update ang sakyanan ngadto sa Available
            cfg.updateData("UPDATE tbl_cars SET status = 'Available' WHERE car_id = " + c_id);
            
            JOptionPane.showMessageDialog(this, "Approved! Na-uli na ang sakyanan ug available na kini pag-usab.");
            loadTable(); // I-refresh ang table aron mobalhin ang record sa ubos (history)
        } catch (Exception e) {
            System.out.println("Approval Error: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_btn_returnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       Admin.Admindashboard ds = new Admin.Admindashboard();
    ds.setVisible(true); // Mobalik sa Admin Dashboard
    this.dispose();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
     // 1. Tawgon ang Session instance
    main.Session sess = main.Session.getInstance();
    
    // 2. Check kon ang email sa session kay empty (pasabot wala ni-login)
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        
        // 3. Pakita og Security Alert
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!", "Access Denied", javax.swing.JOptionPane.ERROR_MESSAGE);
        
        // 4. I-redirect sa Login page
        main.Login log = new main.Login();
        log.setVisible(true);
        
        // 5. I-close kining ReturnCar frame
        this.dispose();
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
            java.util.logging.Logger.getLogger(ReturnCar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReturnCar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReturnCar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReturnCar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReturnCar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_return;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl_rented;
    // End of variables declaration//GEN-END:variables
}
