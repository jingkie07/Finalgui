/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Users;

import config.config;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import main.Session;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.JFileChooser;
/**
 *
 * @author Jingkie
 */
public class userbookingdetails extends javax.swing.JFrame {
 config cfg = new config();

    /**
     * Creates new form userbookingdetails
     */
    public userbookingdetails() {
        initComponents();
       // --- BUTTON STYLING (Standard Theme) ---
    javax.swing.JButton[] actionButtons = {btn_view_receipt, jButton1, btn_search};

    for (javax.swing.JButton btn : actionButtons) {
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        // "Flat UI" style para limpyo tan-awon
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btn == jButton1) { // Back Button (Red)
                    btn.setBackground(new java.awt.Color(204, 0, 0));
                } else { // View Receipt ug Search (Orange)
                    btn.setBackground(new java.awt.Color(255, 153, 51));
                }
                btn.setForeground(java.awt.Color.WHITE);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                // Balik sa default light orange background
                btn.setBackground(new java.awt.Color(255, 204, 153));
                btn.setForeground(java.awt.Color.BLACK);
            }
        });
    }

    // Kani nga code sa Table Renderer (Existing na ni nimo, pasagdi lang)
    car_Rental_Table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        // ... (imong existing renderer code) ...
    });

    displayMyRentals("");
    }
    
   // KANI NGA CONSTRUCTOR MAO'Y DAWATON GIKAN SA userbookacar
public userbookingdetails(int id, String name, String price, String imgPath) {
        initComponents(); 
        
        if (name != null) { this.lbl_car.setText(name); }
        if (price != null) { this.lbl_start.setText(price); }
        
        if (imgPath != null && !imgPath.isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(imgPath);
                Image img = icon.getImage().getScaledInstance(lbl_image.getWidth(), lbl_image.getHeight(), Image.SCALE_SMOOTH);
                lbl_image.setIcon(new ImageIcon(img));
            } catch (Exception e) {
                System.out.println("Image Error: " + e.getMessage());
            }
        }
        displayMyRentals(""); 
    }

// DEFAULT CONSTRUCTOR (Para dili mo-error ang NetBeans)


public void displayMyRentals(String searchTerm) {
    try {
        main.Session sess = main.Session.getInstance();
        int loggedInId = sess.getId(); 

        // 1. SQL Query - Gi-apil ang image_path sa SELECT
        String sql = "SELECT r.r_id AS 'Rental ID', "
                   + "c.car_name AS 'Car Model', "
                   + "r.start_date AS 'Start Date', "
                   + "r.end_date AS 'End Date', "
                   + "r.total_fee AS 'Total PHP', "
                   + "r.r_status AS 'Status', "
                   + "c.image_path AS 'Image' " // Column Index 6
                   + "FROM tbl_rentals r "
                   + "JOIN tbl_cars c ON r.car_id = c.car_id "
                   + "WHERE r.u_id = '" + loggedInId + "' ";

        if (searchTerm != null && !searchTerm.isEmpty()) {
            sql += "AND (c.car_name LIKE '%" + searchTerm + "%' "
                + "OR r.r_status LIKE '%" + searchTerm + "%' "
                + "OR r.r_id LIKE '%" + searchTerm + "%') ";
        }

        sql += "ORDER BY r.r_id DESC"; 

        // 2. I-display ang data
        cfg.displayData(sql, car_Rental_Table); 

        // 3. I-apply ang Table Design ug Image Renderer
        car_Rental_Table.setRowHeight(60); // Tas-on para sa picture
        setupTableDesign();
        setImageColumn(car_Rental_Table, 6); // I-render ang picture sa Column 6

        // 4. Opsyonal: I-adjust ang widths
        if (car_Rental_Table.getColumnCount() > 0) {
            car_Rental_Table.getColumnModel().getColumn(0).setPreferredWidth(50);
            car_Rental_Table.getColumnModel().getColumn(6).setPreferredWidth(100);
        }

    } catch (Exception e) {
        System.out.println("Error displaying rentals: " + e.getMessage());
    }
}
private void setupTableDesign() {
    car_Rental_Table.setShowGrid(false);
    car_Rental_Table.setIntercellSpacing(new java.awt.Dimension(0, 0));
    
    car_Rental_Table.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
    car_Rental_Table.getTableHeader().setBackground(new java.awt.Color(245, 245, 245));

    // CUSTOM RENDERER PARA SA STATUS (Column 5)
    car_Rental_Table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));

            if (isSelected) {
                c.setBackground(new java.awt.Color(255, 229, 204));
                c.setForeground(java.awt.Color.BLACK);
            } else {
                c.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(252, 252, 252));
                c.setForeground(java.awt.Color.BLACK);
            }

            // COLOR CODING PARA SA STATUS (Column 5)
            if (column == 5 && value != null) {
                String status = value.toString();
                c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
                
                if(status.equalsIgnoreCase("Approved")) c.setForeground(new java.awt.Color(0, 153, 51));
                else if(status.equalsIgnoreCase("Pending")) c.setForeground(new java.awt.Color(204, 153, 0));
                else if(status.equalsIgnoreCase("Cancelled")) c.setForeground(new java.awt.Color(204, 0, 0));
                else if(status.equalsIgnoreCase("Returned")) c.setForeground(new java.awt.Color(0, 102, 204));
            }
            
            return c;
        }
    });
}
// METHOD PARA SA PICTURE SA SULOD SA TABLE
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


private void saveReceiptToFile(String content, String rentId) {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Save Your Receipt");
    
    // I-set ang default filename
    fileChooser.setSelectedFile(new java.io.File("Rental_Receipt_" + rentId + ".txt"));

    int userSelection = fileChooser.showSaveDialog(this);
    
    if (userSelection == JFileChooser.APPROVE_OPTION) {
        java.io.File fileToSave = fileChooser.getSelectedFile();
        try (PrintWriter out = new PrintWriter(new FileWriter(fileToSave))) {
            out.println(content);
            JOptionPane.showMessageDialog(this, "Receipt successfully saved to: " + fileToSave.getAbsolutePath());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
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
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lbl_car = new javax.swing.JLabel();
        lbl_start = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        car_Rental_Table = new javax.swing.JTable();
        btn_view_receipt = new javax.swing.JButton();
        lbl_image = new javax.swing.JLabel();
        search_field = new javax.swing.JTextField();
        btn_search = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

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
        jLabel1.setText("MY BOOKING HISTORY");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 30, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 3, 980, 110));

        jPanel3.setBackground(new java.awt.Color(255, 204, 153));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_car.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jPanel3.add(lbl_car, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 100, 30));
        jPanel3.add(lbl_start, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 140, 40));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 30, -1, -1));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        car_Rental_Table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        car_Rental_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                car_Rental_TableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(car_Rental_Table);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 560, 270));

        btn_view_receipt.setBackground(new java.awt.Color(255, 204, 153));
        btn_view_receipt.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_view_receipt.setText("View Reciept");
        btn_view_receipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_view_receiptActionPerformed(evt);
            }
        });
        jPanel4.add(btn_view_receipt, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 290, -1, 40));
        jPanel4.add(lbl_image, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 80, 230, 160));

        search_field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                search_fieldKeyReleased(evt);
            }
        });
        jPanel4.add(search_field, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 130, 30));

        btn_search.setBackground(new java.awt.Color(255, 204, 153));
        btn_search.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_search.setText("Search");
        btn_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_searchActionPerformed(evt);
            }
        });
        jPanel4.add(btn_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 20, -1, -1));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 290, 100, 40));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 850, 360));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 980, 360));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -7, 990, 470));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new Userdashboard().setVisible(true); // Open Admin Dashboard
         this.dispose(); 
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
      // 1. Kuhaon ang Session data
    main.Session sess = main.Session.getInstance();
    
    // 2. Susiha kon naay email (validation kon naka-login ba)
    if (sess.getEmail() == null || sess.getEmail().isEmpty()) {
        
        // I-notify ang intruder
        javax.swing.JOptionPane.showMessageDialog(this, "Security Alert: Access denied. Log in first to view your bookings!");
        
        // I-redirect sa Login Page
        new main.Login().setVisible(true);
        
        // I-close kining current window
        this.dispose();
   // Sa sulod sa formWindowActivated...
} else {
    displayMyRentals(""); // I-load tanan records
}
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void btn_view_receiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_view_receiptActionPerformed
    int rowIndex = car_Rental_Table.getSelectedRow();

    // 1. Siguroha nga naay napili nga row
    if (rowIndex < 0) {
        JOptionPane.showMessageDialog(this, "Please select a booking from the table first!", "No Selection", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        // 2. Kuhaon ang Status (Column 5 sa imong Table)
        String status = car_Rental_Table.getValueAt(rowIndex, 5).toString();

        // 3. Validation: Kinahanglan Approved o Returned para naay receipt
        if (status.equalsIgnoreCase("Pending") || status.equalsIgnoreCase("Pending Return") || status.equalsIgnoreCase("Cancelled")) {
            JOptionPane.showMessageDialog(this, 
                "Receipt is not available for '" + status + "' status.\nIt must be 'Approved' or 'Returned'.", 
                "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 4. Retrieve Data para sa Receipt (Siguroha ang column indexes: 0=ID, 1=Car, 2=Start, 3=End, 4=Total)
        String id = car_Rental_Table.getValueAt(rowIndex, 0).toString();
        String car = car_Rental_Table.getValueAt(rowIndex, 1).toString();
        String start = car_Rental_Table.getValueAt(rowIndex, 2).toString();
        String end = car_Rental_Table.getValueAt(rowIndex, 3).toString(); 
        String total = car_Rental_Table.getValueAt(rowIndex, 4).toString();   
        
        main.Session sess = main.Session.getInstance();
        String customer = sess.getFname() + " " + sess.getLname();

        // 5. I-format ang Receipt
        String receiptContent =  
              "==========================================\n"
            + "          OFFICIAL RENTAL RECEIPT          \n"
            + "==========================================\n"
            + " Receipt No : #RENT-" + id + "\n"
            + " Customer   : " + customer + "\n"
            + "------------------------------------------\n"
            + " Car Model  : " + car + "\n"
            + " Start Date : " + start + "\n"
            + " End Date   : " + end + "\n"
            + "------------------------------------------\n"
            + " TOTAL PAID : PHP " + total + "\n"
            + " STATUS     : " + status.toUpperCase() + "\n"
            + "==========================================\n"
            + " Date Printed: " + java.time.LocalDate.now() + "\n"
            + "==========================================";

        // 6. Option Dialog (View o Download)
        Object[] options = {"View Only", "Download Receipt", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this, 
                "What would you like to do with your receipt?", 
                "Receipt Options", 
                JOptionPane.YES_NO_CANCEL_OPTION, 
                JOptionPane.QUESTION_MESSAGE, 
                null, options, options[0]);

        if (choice == 0) { // VIEW ONLY
            javax.swing.JTextArea txtArea = new javax.swing.JTextArea(receiptContent);
            txtArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
            txtArea.setEditable(false);
            JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(txtArea), "Receipt Preview", JOptionPane.INFORMATION_MESSAGE);
            
        } else if (choice == 1) { // DOWNLOAD
            saveReceiptToFile(receiptContent, id);
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error processing receipt: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_view_receiptActionPerformed

    private void car_Rental_TableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_car_Rental_TableMouseClicked
  int rowIndex = car_Rental_Table.getSelectedRow();
    
    if (rowIndex < 0) return;

    // 1. Kuhaon ang Rental ID gikan sa Table (Column 0)
    String rentalID = car_Rental_Table.getValueAt(rowIndex, 0).toString();

    try {
        // 2. SQL Query - Siguroha nga 'image_path' ang ngalan sa column sa tbl_cars
        // Kung 'car_image_path' o 'c_img', usba lang ang 'image_path' sa ubos:
        String query = "SELECT c.image_path FROM tbl_rentals r "
                     + "JOIN tbl_cars c ON r.car_id = c.car_id "
                     + "WHERE r.r_id = '" + rentalID + "'";
        
        ResultSet rs = cfg.getData(query);
        
        if (rs.next()) {
            // Gamit ta og index 1 para dili na mag-error bisan unsa pa ang column name
            String path = rs.getString(1); 
            
            if (path != null && !path.isEmpty()) {
                // 3. I-load ug i-scale ang image
                ImageIcon icon = new ImageIcon(path);
                
                // Siguroha nga ang lbl_image naay sakto nga size sa Design View
                int width = lbl_image.getWidth() > 0 ? lbl_image.getWidth() : 230;
                int height = lbl_image.getHeight() > 0 ? lbl_image.getHeight() : 160;
                
                Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                lbl_image.setIcon(new ImageIcon(img));
                lbl_image.setText(""); // Tangtangon ang "No Image" text
            } else {
                lbl_image.setIcon(null);
                lbl_image.setText("No Path in Database");
            }
        }
    } catch (Exception e) {
        System.out.println("Error loading image: " + e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_car_Rental_TableMouseClicked

    private void btn_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_searchActionPerformed
       displayMyRentals(search_field.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_searchActionPerformed

    private void search_fieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_search_fieldKeyReleased
       displayMyRentals(search_field.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_search_fieldKeyReleased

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
            java.util.logging.Logger.getLogger(userbookingdetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(userbookingdetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(userbookingdetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(userbookingdetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new userbookingdetails().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_search;
    private javax.swing.JButton btn_view_receipt;
    private javax.swing.JTable car_Rental_Table;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_car;
    private javax.swing.JLabel lbl_image;
    private javax.swing.JLabel lbl_start;
    private javax.swing.JTextField search_field;
    // End of variables declaration//GEN-END:variables

    
}
