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
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Jingkie
 */
public class userbookacar extends javax.swing.JFrame {
config cfg = new config();
    /**
     * Creates new form userbookacar
     */
    public userbookacar() {
        initComponents();
       
    
    // 1. Siguroa nga "Available" ang default selection
    loadCarTable(); 

   // 2. --- BUTTON STYLING & HOVER LOGIC ---
    // jButton1 (Rent) ug jButton3 (Back)
    javax.swing.JButton[] actionButtons = {jButton1, jButton3};

    for (javax.swing.JButton btn : actionButtons) {
        // Basic UI Fixes
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setBorderPainted(true);
        
        // Importante ni para sa Nimbus Look and Feel para mugana ang setBackground
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        
        // Initial Background Color (Light Orange/Beige)
        btn.setBackground(new java.awt.Color(255, 204, 153));
        btn.setForeground(java.awt.Color.BLACK);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btn == jButton3) { 
                    // BACK BUTTON -> RED
                    btn.setBackground(new java.awt.Color(204, 0, 0)); 
                } else { 
                    // RENT BUTTON -> ORANGE
                    btn.setBackground(new java.awt.Color(255, 153, 51)); 
                }
                btn.setForeground(java.awt.Color.WHITE);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                // BALIK SA ORIGINAL COLOR
                btn.setBackground(new java.awt.Color(255, 204, 153));
                btn.setForeground(java.awt.Color.BLACK);
            }
        });
    }
    setupTableDesign();
    }
public void loadCarTable() {
    // 1. Kuhaon ang filter gikan sa ComboBox
    String selectedCategory = (cb_category.getSelectedItem() == null) ? "All" : cb_category.getSelectedItem().toString();
    
    // 2. SQL Query (Siguroha nga 'image_path' ang column name sa imong database)
    String sql = "SELECT car_id, car_name, car_type, price_perday, status, image_path FROM tbl_cars WHERE status = 'Available'";

    if (!selectedCategory.equals("All")) {
        sql += " AND car_type = '" + selectedCategory + "'";
    }

    try {
        // 3. I-display ang data gamit ang imong config class
        cfg.displayData(sql, car_table);
        
        // 4. I-set ang Row Height (Importante para makita ang picture)
        car_table.setRowHeight(60); 

        // 5. I-setup ang Table Headers
        car_table.getColumnModel().getColumn(0).setHeaderValue("ID");
        car_table.getColumnModel().getColumn(1).setHeaderValue("Car Name");
        car_table.getColumnModel().getColumn(2).setHeaderValue("Type");
        car_table.getColumnModel().getColumn(3).setHeaderValue("Price/Day");
        car_table.getColumnModel().getColumn(4).setHeaderValue("Status");
        car_table.getColumnModel().getColumn(5).setHeaderValue("Preview"); // Column para sa Image

        // 6. TAWGON ANG MGA DESIGN METHODS
        setupTableDesign();       // Para sa colors ug fonts
        setImageColumn(car_table, 5); // Para mogawas ang picture sa Column 5
        
    } catch (Exception e) {
        System.out.println("Load Table Error: " + e.getMessage());
    }
}

// KANI NGA METHOD MAO'Y MO-RENDER SA PICTURE SA SULOD SA TABLE
private void setImageColumn(javax.swing.JTable table, int columnIndex) {
    table.getColumnModel().getColumn(columnIndex).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            javax.swing.JLabel label = new javax.swing.JLabel();
            
            if (value != null && !value.toString().isEmpty()) {
                String imagePath = value.toString();
                try {
                    ImageIcon icon = new ImageIcon(imagePath);
                    // I-resize ang image para mo-igo sa cell (60px width, 50px height)
                    Image img = icon.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(img));
                    label.setHorizontalAlignment(javax.swing.JLabel.CENTER);
                } catch (Exception e) {
                    label.setText("No Image");
                }
            } else {
                label.setText("No Path");
            }

            // Para magpabilin ang selection color (peach/orange) inig click sa row
            if (isSelected) {
                label.setOpaque(true);
                label.setBackground(table.getSelectionBackground());
            }
            
            return label;
        }
    });
}
private void setupTableDesign() {
    // 1. Basic Table Setup
    car_table.setShowGrid(false);
    car_table.setIntercellSpacing(new java.awt.Dimension(0, 0));
    car_table.setRowHeight(40); // Mas baga para "premium" tan-awon
    
    // Header Styling
    car_table.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
    car_table.getTableHeader().setBackground(new java.awt.Color(245, 245, 245));
    car_table.getTableHeader().setReorderingAllowed(false);

    // 2. Custom Renderer para sa Selection ug Colors
    car_table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Text padding
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 15, 0, 15));

            if (isSelected) {
                c.setBackground(new java.awt.Color(255, 229, 204)); // Light Peach selection
                c.setForeground(java.awt.Color.BLACK);
            } else {
                // Zebra stripes (alternate row colors)
                if (row % 2 == 0) {
                    c.setBackground(java.awt.Color.WHITE);
                } else {
                    c.setBackground(new java.awt.Color(252, 252, 252));
                }
                c.setForeground(java.awt.Color.BLACK);
            }

            // Highlighting sa Price Column (Index 3)
            if (column == 3) {
                c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
                c.setForeground(new java.awt.Color(204, 102, 0)); // Dark Orange para sa presyo
            }
            
            // Status Column (Index 4)
            if (column == 4) {
                c.setForeground(new java.awt.Color(0, 153, 51)); // Green kay 'Available' ra man atong gipakita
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

        tbn_rent = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        image_label = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        car_table = new javax.swing.JTable();
        cb_category = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        tbn_rent.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        tbn_rent.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 150, 400));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("USER BOOK A CAR");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 30, -1, -1));

        tbn_rent.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1010, 100));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Rent");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 320, 70, 40));

        jButton3.setBackground(new java.awt.Color(255, 204, 153));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("Back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 320, 80, 40));
        jPanel1.add(image_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 110, 190, 170));

        car_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        car_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                car_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(car_table);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 570, 320));

        cb_category.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Sedan", "SUV", "Van", "Economy" }));
        cb_category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cb_categoryActionPerformed(evt);
            }
        });
        jPanel1.add(cb_category, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 10, 120, 30));

        tbn_rent.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 880, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tbn_rent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tbn_rent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void car_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_car_tableMouseClicked
   int row = car_table.getSelectedRow();
    if (row != -1) {
        try {
            // Siguroa nga sakto ang index sa imong image_path (Index 5)
            String path = car_table.getValueAt(row, 5).toString();
            
            if (path != null && !path.isEmpty()) {
                ImageIcon icon = new ImageIcon(path);
                // I-scale ang image para mo-fit sa JLabel size
                Image img = icon.getImage().getScaledInstance(image_label.getWidth(), image_label.getHeight(), Image.SCALE_SMOOTH);
                image_label.setIcon(new ImageIcon(img));
            }
        } catch (Exception e) {
            image_label.setIcon(null);
            image_label.setText("No Image Available");
        }
    }
// TODO add your handling code here:
    }//GEN-LAST:event_car_tableMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
   int row = car_table.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Please select a car first!");
        return;
    }

    try {
        String id = car_table.getValueAt(row, 0).toString(); 
        String name = car_table.getValueAt(row, 1).toString();
        // Index 2 is Category, Index 3 is Price
        String price = car_table.getValueAt(row, 3).toString(); 
        String path = car_table.getValueAt(row, 5).toString();

        bookingDetails bd = new bookingDetails(Integer.parseInt(id), name, price, path);
        bd.setVisible(true);
        this.dispose();
            
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }

// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
     main.Session sess = main.Session.getInstance();
    
    // I-load lang gihapon ang table para naay makita
    loadCarTable();

    // Kani ra nga part ang mo-check kon "intruder" ba ang nisulod
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!");
        new main.Login().setVisible(true);
        this.dispose();
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       new Userdashboard().setVisible(true); // Open Admin Dashboard
         this.dispose();// TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void cb_categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb_categoryActionPerformed
        loadCarTable();
// TODO add your handling code here:
    }//GEN-LAST:event_cb_categoryActionPerformed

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
            java.util.logging.Logger.getLogger(userbookacar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(userbookacar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(userbookacar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(userbookacar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new userbookacar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable car_table;
    private javax.swing.JComboBox<String> cb_category;
    private javax.swing.JLabel image_label;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel tbn_rent;
    // End of variables declaration//GEN-END:variables
}
