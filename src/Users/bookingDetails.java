/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Users;

import config.config;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import main.Login;


/**
 *
 * @author Jingkie
 */
public class bookingDetails extends javax.swing.JFrame {
    private double dailyRate = 0;
 private int selectedCarId;
 config cfg = new config();
 // Kani nga mga variables magamit sa tibuok class
    

    
public bookingDetails(int id, String name, String price, String imgPath) {
    // 1. KINI GYUD DAPAT ANG PINAKA-UNA NGA LINE!
    initComponents(); 

    // --- BUTTON STYLING (Custom Hover Colors) ---
javax.swing.JButton[] actionButtons = {jButton1, jButton2};

for (javax.swing.JButton btn : actionButtons) {
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn.setFocusPainted(false);
    btn.setContentAreaFilled(true);
    btn.setOpaque(true);
    
    // Default Color para sa duha
    btn.setBackground(new java.awt.Color(255, 204, 153)); 
    btn.setForeground(java.awt.Color.BLACK);

    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            if (btn == jButton2) { 
                // CANCEL BUTTON -> RED
                btn.setBackground(new java.awt.Color(255, 51, 51)); 
            } else { 
                // CONFIRM BUTTON -> ORANGE (or Green if you prefer)
                btn.setBackground(new java.awt.Color(255, 153, 51));
            }
            btn.setForeground(java.awt.Color.WHITE);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            // Balik sa original background color
            btn.setBackground(new java.awt.Color(255, 204, 153));
            btn.setForeground(java.awt.Color.BLACK);
        }
    });
    }

    // --- DATA LOADING ---
    try {
        this.selectedCarId = id; 
        if (name != null) lbl_car.setText(name);
        if (price != null) {
            lbl_start.setText(price);
            this.dailyRate = Double.parseDouble(price);
        }
        if (lbl_image != null && imgPath != null) {
            lbl_image.setIcon(ResizeImage(imgPath));
        }
        
        // Auto-fill sa Start Date
        txt_start.setText(java.time.LocalDate.now().toString());
        
    } catch (Exception e) {
        System.out.println("Constructor Error: " + e.getMessage());
    }
}
    /**
     * Creates new form mybookings
     */
public javax.swing.ImageIcon ResizeImage(String ImagePath) {
    javax.swing.ImageIcon MyImage = new javax.swing.ImageIcon(ImagePath);
    java.awt.Image img = MyImage.getImage();
    java.awt.Image newImg = img.getScaledInstance(lbl_image.getWidth(), lbl_image.getHeight(), java.awt.Image.SCALE_SMOOTH);
    javax.swing.ImageIcon image = new javax.swing.ImageIcon(newImg);
    return image;
}
    public bookingDetails() {
        initComponents();
    }


public void setDetails(String name, String price, String imgPath) {
    lbl_car.setText(name);
    lbl_start.setText(price);
    
    if (imgPath != null && !imgPath.isEmpty()) {
        lbl_image.setIcon(ResizeImage(imgPath));
    }

    try {
        this.dailyRate = Double.parseDouble(price);
    } catch (NumberFormatException e) {
        this.dailyRate = 0;
    }
    
    // DocumentListener para sa auto-calculate
    javax.swing.event.DocumentListener dl = new javax.swing.event.DocumentListener() {
        public void insertUpdate(javax.swing.event.DocumentEvent e) { computeTotal(); } // Kinahanglan match sa imong method name
        public void removeUpdate(javax.swing.event.DocumentEvent e) { computeTotal(); }
        public void changedUpdate(javax.swing.event.DocumentEvent e) { computeTotal(); }
    };

    // I-apply ang listener sa imong text fields
    txt_end.getDocument().addDocumentListener(dl);
    txt_start.getDocument().addDocumentListener(dl);
}
private void computeTotal() {
    try {
        String sDate = txt_start.getText().trim();
        String eDate = txt_end.getText().trim();

        if (!sDate.isEmpty() && !eDate.isEmpty()) {
            java.time.LocalDate d1 = java.time.LocalDate.parse(sDate);
            java.time.LocalDate d2 = java.time.LocalDate.parse(eDate);

            long days = java.time.temporal.ChronoUnit.DAYS.between(d1, d2);

            if (days > 0) {
                double total = days * dailyRate;
                lbl_total.setText("Total: PHP " + String.format("%.2f", total));
            } else {
                lbl_total.setText("Total: PHP 0.00");
            }
        }
    } catch (Exception e) {
        // Pasagdan lang ni para dili saba samtang nag-type pa ang user
        lbl_total.setText("Total: PHP 0.00");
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

        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbl_car = new javax.swing.JLabel();
        lbl_start = new javax.swing.JLabel();
        lbl_image = new javax.swing.JLabel();
        txt_start = new javax.swing.JTextField();
        txt_end = new javax.swing.JTextField();
        lbl_total = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 350, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 130, 350));

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("BOOKING");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 40, -1, -1));

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 110));

        lbl_car.setBackground(new java.awt.Color(255, 204, 153));
        lbl_car.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jPanel3.add(lbl_car, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, 130, 40));

        lbl_start.setBackground(new java.awt.Color(255, 204, 153));
        lbl_start.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jPanel3.add(lbl_start, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 240, 150, 40));

        lbl_image.setBackground(new java.awt.Color(255, 204, 153));
        jPanel3.add(lbl_image, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 280, 280, 170));

        txt_start.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_startActionPerformed(evt);
            }
        });
        txt_start.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_startKeyReleased(evt);
            }
        });
        jPanel3.add(txt_start, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 130, 170, 40));

        txt_end.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_endKeyReleased(evt);
            }
        });
        jPanel3.add(txt_end, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 220, 170, 40));

        lbl_total.setBackground(new java.awt.Color(255, 204, 153));
        lbl_total.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jPanel3.add(lbl_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 290, 270, 40));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Confirm");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 400, -1, 30));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Cancel");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 400, 100, 30));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel2.setText("Car Name:");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, -1, 30));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel3.setText("Price:");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, 60, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel4.setText("Image:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 320, -1, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel5.setText("Start Date:");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 130, 90, 40));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel6.setText("End Date:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 220, 90, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txt_startActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_startActionPerformed
       
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_startActionPerformed

    private void txt_startKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_startKeyReleased
     computeTotal();

// TODO add your handling code here:
    }//GEN-LAST:event_txt_startKeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
try {
    // 1. Validation
    if (txt_start.getText().trim().isEmpty() || txt_end.getText().trim().isEmpty() || lbl_total.getText().equals("Total: PHP 0.00")) {
        JOptionPane.showMessageDialog(this, "Palihog isulod ang saktong Start ug End Date!");
        return;
    }

    main.Session sess = main.Session.getInstance();
    int userId = sess.getId();
    
    // 2. Formatting total value
    String totalValue = lbl_total.getText().replace("Total: PHP ", "").trim();

    // 3. SQL INSERT
    String sql = String.format(
        "INSERT INTO tbl_rentals (u_id, car_id, start_date, end_date, total_fee, r_status) " +
        "VALUES (%d, %d, '%s', '%s', '%s', 'Pending')",
        userId, selectedCarId, txt_start.getText().trim(), txt_end.getText().trim(), totalValue
    );

    // 4. Execution (Assuming addData is void)
    cfg.addData(sql);
    
    // 5. Update car status
    cfg.updateData("UPDATE tbl_cars SET status = 'Rented' WHERE car_id = " + selectedCarId);
    
    JOptionPane.showMessageDialog(this, "Booking Requested Successfully!");
    
    // 6. Navigation
    new userbookacar().setVisible(true);
    this.dispose();

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error saving booking: " + e.getMessage());
}
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this booking?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
    
    if (response == JOptionPane.YES_OPTION) {
        new userbookacar().setVisible(true);
        this.dispose();
    }
// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
   main.Session sess = main.Session.getInstance();
    
    if (sess.getEmail() == null) {
        JOptionPane.showMessageDialog(this, "Please log in first!");
        new main.Login().setVisible(true);
        this.dispose();
        return;
    }

    // Siguroha nga ang role dili null sa dili pa i-check
    String userRole = (sess.getU_role() != null) ? sess.getU_role().trim() : "";
    
    if (userRole.equalsIgnoreCase("Admin")) {
         JOptionPane.showMessageDialog(this, "Admins cannot book cars.");
         this.dispose();
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void txt_endKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_endKeyReleased
        computeTotal();
// TODO add your handling code here:
    }//GEN-LAST:event_txt_endKeyReleased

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
            java.util.logging.Logger.getLogger(bookingDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(bookingDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(bookingDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(bookingDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new bookingDetails().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lbl_car;
    private javax.swing.JLabel lbl_image;
    private javax.swing.JLabel lbl_start;
    private javax.swing.JLabel lbl_total;
    private javax.swing.JTextField txt_end;
    private javax.swing.JTextField txt_start;
    // End of variables declaration//GEN-END:variables

}
