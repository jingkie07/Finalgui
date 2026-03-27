/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Jingkie
 */
public class carmanagement extends javax.swing.JFrame {

    /**
     * Creates new form carmanagement
     */
    public carmanagement() {
        initComponents();
        // 1. Button Styling & Hover Effects
        JButton[] actionButtons = {jButton1, jButton2, jButton3, jButton4, jButton5};
        for (JButton btn : actionButtons) {
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setFocusPainted(false);
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    if (btn == jButton3) btn.setBackground(new Color(204, 0, 0)); // Delete
                    else btn.setBackground(new Color(255, 153, 51));
                    btn.setForeground(Color.WHITE);
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (btn == jButton3) btn.setBackground(new Color(255, 51, 51));
                    else btn.setBackground(new Color(255, 204, 153));
                    btn.setForeground(Color.BLACK);
                }
            });
        }

        // 2. Initial Load
        updateTable(); 
    }

   private void setupTableDesign() {
    // Basic Table Settings
    tblCars.setShowGrid(false); 
    tblCars.setIntercellSpacing(new java.awt.Dimension(0, 0)); 
    tblCars.setRowHeight(60); 
    
    tblCars.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
    tblCars.getTableHeader().setReorderingAllowed(false);

    // Custom Renderer para sa Status ra ang naay kolor
    tblCars.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // 1. I-reset ang style sa tanang cells (Plain Black)
            c.setForeground(Color.BLACK);
            c.setFont(new Font("SansSerif", Font.PLAIN, 12));
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));

            // 2. I-apply ang kolor kon kini ang Status Column (Index 4)
            if (column == 4 && value != null) {
                String status = value.toString();
                if (status.equalsIgnoreCase("Available")) {
                    c.setForeground(new Color(0, 102, 51)); // Dark Green
                    c.setFont(c.getFont().deriveFont(Font.BOLD)); // Bold para sa Available
                } else {
                    c.setForeground(new Color(204, 0, 0)); // Red para sa Rented/Not Available
                }
            }

            // 3. Selection Style (Kon gi-click ang row)
            if (isSelected) {
                c.setBackground(new Color(255, 229, 204));
                // Paneguroon nga dili mo-itom ang status inig click
                if (column != 4) c.setForeground(Color.BLACK);
            } else {
                c.setBackground(Color.WHITE);
            }
            
            return c;
        }
    });
}

    public void updateTable() {
    // 1. Column Names (Gi-ilis ang "Path" sa "Preview")
    String[] columnNames = {"ID", "Car Name", "Category", "Price", "Status", "Preview"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0);
    String sql = "SELECT car_id, car_name, car_type, price_perday, status, image_path FROM tbl_cars";

    try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:sqlite:users.db");
         java.sql.Statement stmt = conn.createStatement();
         java.sql.ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("car_id"), 
                rs.getString("car_name"), 
                rs.getString("car_type"), 
                rs.getInt("price_perday"), 
                rs.getString("status"), 
                rs.getString("image_path") // Kini ang i-render as image
            });
        }
        tblCars.setModel(model);
        
        // 2. Table Settings
        tblCars.setRowHeight(60); // Mas dako para makita ang picture
        setupTableDesign();
        setImageColumn(tblCars, 5); // I-render ang Column 5 (Preview) as Image

    } catch (java.sql.SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}

    private void hidePathColumn() {
        tblCars.getColumnModel().getColumn(5).setMinWidth(0);
        tblCars.getColumnModel().getColumn(5).setMaxWidth(0);
        tblCars.getColumnModel().getColumn(5).setPreferredWidth(0);
    }

    public void searchTable(String query) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Car Name", "Category", "Price", "Status", "Path"}, 0);
        String sql = "SELECT * FROM tbl_cars WHERE car_name LIKE ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:sqlite:users.db");
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + query + "%");
            java.sql.ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("car_id"), rs.getString("car_name"), rs.getString("car_type"),
                    rs.getInt("price_perday"), rs.getString("status"), rs.getString("image_path")
                });
            }
            tblCars.setModel(model);
            hidePathColumn();
            setupTableDesign(); // <--- Gi-tawag na diri!
        } catch (Exception e) {}
    }

// MOUSE CLICK EVENT - I-paste ni sa sulod sa tblCarsMouseClicked

private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblCars.getSelectedRow();
    if (row == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please select a car from the table first!");
    } else {
        String id = tblCars.getValueAt(row, 0).toString(); // Gets the ID from the first column
        
        // Now you can run a "DELETE FROM cars WHERE car_id = " + id;
        // Then call updateTable() again to refresh!
    }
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
                    // I-scale ang picture sa 80x50 size
                    Image img = icon.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(img));
                } catch (Exception e) {
                    label.setText("No Image");
                }
            }
            
            // Stylings para sa Selection
            if (isSelected) {
                label.setOpaque(true);
                label.setBackground(new java.awt.Color(255, 229, 204));
            } else {
                label.setOpaque(true);
                label.setBackground(java.awt.Color.WHITE);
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
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCars = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        lbl_preview = new javax.swing.JLabel();
        cb_type_filter = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(255, 51, 51));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 204, 153));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 90, 180, 400));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("CAR MANAGEMENT");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 20, 430, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 0, 1240, 90));

        tblCars.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Price", "Status"
            }
        ));
        tblCars.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCarsMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblCars);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 140, 670, 300));

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 100, 150, 30));

        jButton5.setBackground(new java.awt.Color(255, 204, 153));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton5.setText("Seach");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 110, -1, -1));
        jPanel1.add(lbl_preview, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 170, 210, 210));

        cb_type_filter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Sedan", "SUV", "Van", "Economy" }));
        cb_type_filter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cb_type_filterActionPerformed(evt);
            }
        });
        jPanel1.add(cb_type_filter, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 140, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1158, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 486, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new addcar().setVisible(true); // Open Admin Dashboard
         this.dispose();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    int row = tblCars.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a car from the table first!");
    } else {
        // Kuhaon ang data gikan sa table rows
        String id = tblCars.getValueAt(row, 0).toString(); 
        String name = tblCars.getValueAt(row, 1).toString();
        String category = tblCars.getValueAt(row, 2).toString(); 
        String price = tblCars.getValueAt(row, 3).toString();    
        String status = tblCars.getValueAt(row, 4).toString();   
        String path = tblCars.getValueAt(row, 5).toString(); // Kini ang path sa picture!

        editcar ec = new editcar();
        
        // Siguroa nga ang setCarData sa imong editcar.java modawat og 6 ka parameters
        ec.setCarData(id, name, category, price, status, path);
        
        ec.setVisible(true);
        this.dispose();
    }
// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       int row = tblCars.getSelectedRow(); // tblCars is your JTable

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a car from the table to delete!");
    } else {
        // 1. Get the ID from the first column (index 0)
        String id = tblCars.getValueAt(row, 0).toString();
        String carName = tblCars.getValueAt(row, 1).toString();

        // 2. Ask for confirmation (so they don't delete by accident!)
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete " + carName + "?", 
            "Delete Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM tbl_cars WHERE car_id = ?";

            try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:sqlite:users.db");
                 java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, id);
                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Car deleted successfully!");
                
                // 3. Refresh the table to show it's gone
                updateTable(); 

            } catch (java.sql.SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }
// TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
          
    new Admindashboard().setVisible(true); // Open Admin Dashboard
    this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
       String query = jTextField1.getText().trim();
    searchTable(query);
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        searchTable(jTextField1.getText().trim());
// TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
     // 1. Tawgon ang Session instance
    main.Session sess = main.Session.getInstance();
    
    // 2. Check kon ang email sa session kay null/empty (pasabot wala ka-login)
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        
        // 3. Pakita og Security Alert popup
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!", "Access Denied", javax.swing.JOptionPane.ERROR_MESSAGE);
        
        // 4. I-redirect sa Login frame
        new main.Login().setVisible(true);
        
        // 5. I-close kining Car Management frame
        this.dispose();
    } else {
        // 6. Siguraduha nga Admin ra ang naay access niini nga window
        // (Dili nato gusto nga ang Customer maka-delete og sakyanan)
        if (!sess.getU_role().trim().equalsIgnoreCase("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Admin Access Only!");
            new main.Login().setVisible(true);
            this.dispose();
        }
    }
// TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void tblCarsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCarsMouseClicked
      int row = tblCars.getSelectedRow();
    try {
        String path = tblCars.getValueAt(row, 5).toString(); 
        
        // I-print nato sa Output window para makita nimo kon husto ba ang path
        System.out.println("Image Path: " + path); 

        if (path != null && !path.isEmpty()) {
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(lbl_preview.getWidth(), lbl_preview.getHeight(), Image.SCALE_SMOOTH);
            lbl_preview.setIcon(new ImageIcon(img));
            lbl_preview.setText(""); 
        } else {
            lbl_preview.setIcon(null);
            lbl_preview.setText("No Image Path");
        }
    } catch (Exception e) {
        System.out.println("Error loading image: " + e.getMessage());
        lbl_preview.setIcon(null);
        lbl_preview.setText("Error");
    }

        // TODO add your handling code here:
    }//GEN-LAST:event_tblCarsMouseClicked

    private void cb_type_filterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb_type_filterActionPerformed
    String selectedType = cb_type_filter.getSelectedItem().toString();
    String[] columnNames = {"ID", "Car Name", "Category", "Price", "Status", "Preview"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0);
    
    String sql = selectedType.equals("All") 
        ? "SELECT car_id, car_name, car_type, price_perday, status, image_path FROM tbl_cars"
        : "SELECT car_id, car_name, car_type, price_perday, status, image_path FROM tbl_cars WHERE car_type = ?";

    try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:sqlite:users.db");
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

        if (!selectedType.equals("All")) pstmt.setString(1, selectedType);
        java.sql.ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("car_id"), rs.getString("car_name"), rs.getString("car_type"), 
                rs.getInt("price_perday"), rs.getString("status"), rs.getString("image_path")
            });
        }
        tblCars.setModel(model);
        tblCars.setRowHeight(60);
        setupTableDesign();
        setImageColumn(tblCars, 5); // I-render ang image human sa filter

    } catch (java.sql.SQLException e) {
        System.out.println("Filter Error: " + e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_cb_type_filterActionPerformed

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
            java.util.logging.Logger.getLogger(carmanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(carmanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(carmanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(carmanagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new carmanagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cb_type_filter;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lbl_preview;
    private javax.swing.JTable tblCars;
    // End of variables declaration//GEN-END:variables
}
