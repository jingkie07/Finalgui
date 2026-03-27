/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Users;

import Users.profileforuser;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import main.Login;
import main.Session;
import main.landingpage;
import java.awt.Image;
import java.awt.geom.Ellipse2D;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
/**
 *
 * @author USER34
 */
public class Userdashboard extends javax.swing.JFrame {


    /** Creates new form dashborad */
    public Userdashboard() {
        initComponents();
        // I-apply ang style sa tanang buttons
    styleButton(jButton1);
    styleButton(jButton2);
    styleButton(jButton3);
    styleButton(jButton4);
    styleButton(jButton5);
    styleButton(jButton6);
        displayUserStats();
        setupUserProfile(); // Para sa Circle Image
       setupClickableCards(); // Para sa Status, Total, ug Latest Car cards

        
       
       
    }
private void styleButton(javax.swing.JButton btn) {
    btn.setBorderPainted(false);
    btn.setContentAreaFilled(false);
    btn.setFocusPainted(false);
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    btn.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
    btn.setForeground(java.awt.Color.BLACK);
    btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 20, 0, 0));

    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            btn.setOpaque(true);
            btn.setBackground(new java.awt.Color(255, 225, 190)); // Light hover color
            btn.setForeground(new java.awt.Color(204, 102, 0)); // Text turns orange
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            btn.setOpaque(false);
            btn.setForeground(java.awt.Color.BLACK); // Back to black
        }
    });
}
private void setupClickableCards() {
    // 1. I-set ang cursor ug hover effects para sa tanang cards (4, 5, 6, 7, 8)
    javax.swing.JPanel[] cards = {jPanel4, jPanel5, jPanel6, jPanel7, jPanel8};
    
    for (javax.swing.JPanel card : cards) {
        card.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(card.getBackground().brighter());
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                // Mobalik sa original colors
                if (card == jPanel4) card.setBackground(new java.awt.Color(153,204,255));
                if (card == jPanel5) card.setBackground(new java.awt.Color(153,255,153));
                if (card == jPanel6) card.setBackground(new java.awt.Color(255,255,153));
                if (card == jPanel7) card.setBackground(new java.awt.Color(204,204,255));
                if (card == jPanel8) card.setBackground(new java.awt.Color(255,51,0));
            }
        });
    }

    // 2. STATUS CARD (jPanel4) -> Profile
    jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new profileforuser().setVisible(true);
            dispose();
        }
    });

    // 3. TOTAL RENTALS (jPanel5) -> Booking Details
    jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new userbookingdetails().setVisible(true);
            dispose();
        }
    });

    // 4. LATEST CAR (jPanel6) -> Book a Car
    jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new userbookacar().setVisible(true);
            dispose();
        }
    });

    // 5. RETURN CAR CARD (jPanel7) -> Return Car Dashboard
    jPanel7.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            // Siguraduha nga 'returncar' ang ngalan sa imong class
            new returncar().setVisible(true);
            dispose();
        }
    });

    // 6. LOGOUT CARD (jPanel8) -> With Confirmation Message
    jPanel8.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int confirm = JOptionPane.showConfirmDialog(null, 
                "Do you want to logout?", "Logout Confirmation", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                new main.landingpage().setVisible(true);
                dispose();
            }
            // Kon 'No', walay mahitabo, magpabilin ra sa dashboard
        }
    });
}
 private void setupUserProfile() {
    main.Session sess = main.Session.getInstance();
    
    // 1. Safe display sa ngalan
    if (sess.getName() != null) {
        jLabel9.setText(sess.getName());
    }

    // 2. Safe loading sa Image
    String imagePath = sess.getProfileImage();
    
    try {
        if (imagePath != null && !imagePath.isEmpty() && new File(imagePath).exists()) {
            jLabel8.setIcon(getCircleImage(imagePath, 80, 80));
        } else {
            // Kon null ang path o wala ang file, gamit og default icon gikan sa resources
            java.net.URL defaultImgUrl = getClass().getResource("/images/default_user.png");
            if (defaultImgUrl != null) {
                jLabel8.setIcon(new ImageIcon(new ImageIcon(defaultImgUrl).getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));
            } else {
                System.out.println("Warning: Default image not found in path!");
            }
        }
    } catch (Exception e) {
        System.out.println("Error loading profile image: " + e.getMessage());
    }

    // 3. Click listener
    jLabel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new profileforuser().setVisible(true);
            dispose();
        }
    });
}

   private ImageIcon getCircleImage(String path, int width, int height) {
    try {
        File imgFile = new File(path);
        if (!imgFile.exists()) return null; // Ayaw padayon kon wala ang file

        BufferedImage master = ImageIO.read(imgFile);
        if (master == null) return null; // Ayaw padayon kon guba ang image file

        BufferedImage mask = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = mask.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.fill(new Ellipse2D.Double(0, 0, width, height));
        g2.dispose();

        BufferedImage clipped = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        g2 = clipped.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setClip(new Ellipse2D.Double(0, 0, width, height));
        g2.drawImage(master, 0, 0, width, height, null);
        g2.dispose();

        return new ImageIcon(clipped);
    } catch (Exception e) {
        return null; // I-return ang null para ang setupUserProfile maoy mo-handle sa default image
    }
}
public void displayUserStats() {
    config.config cfg = new config.config();
    main.Session sess = main.Session.getInstance();
    int userId = sess.getId(); 

    // 1. KUHAON ANG ACCOUNT STATUS GIKAN SA tbl_user (Dili sa rentals)
    // Usba ang "u_status" depende sa column name sa imong tbl_user (e.g., status)
    String accountStatus = cfg.getSingleValue("SELECT u_status FROM tbl_user WHERE u_id = '" + userId + "'");
    lbl_status.setText(accountStatus != null ? accountStatus : "No Status");

    // 2. Ihapon pila na ka beses siya naka-rent
    String total = cfg.getSingleValue("SELECT COUNT(*) FROM tbl_rentals WHERE u_id = '" + userId + "'");
    lbl_total_rentals.setText(total != null ? total : "0");

    // 3. Kuhaon ang ngalan sa sakyanan sa iyang latest rental
    String carName = cfg.getSingleValue("SELECT c.car_name FROM tbl_rentals r JOIN tbl_cars c ON r.car_id = c.car_id WHERE r.u_id = '" + userId + "' ORDER BY r.r_id DESC LIMIT 1");
    lbl_latest_car.setText(carName != null ? carName : "None");
}
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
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
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lbl_status = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lbl_total_rentals = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lbl_latest_car = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Home");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 120, 40));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Book Car");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 120, 40));

        jButton3.setBackground(new java.awt.Color(255, 204, 153));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("My Bookings ");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 120, 50));

        jButton4.setBackground(new java.awt.Color(255, 204, 153));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton4.setText("Profile");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 120, 40));

        jButton5.setBackground(new java.awt.Color(255, 204, 153));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton5.setText("Return Car");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, 120, 40));

        jButton6.setBackground(new java.awt.Color(255, 204, 153));
        jButton6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton6.setText("Logout");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 420, 120, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 180, 490));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel4.setText("USER DASHBOARD");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, -1, -1));
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 20, 90, 60));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 86, 60, 20));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 120));

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_status.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jPanel4.add(lbl_status, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 120, 60));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/status.png"))); // NOI18N
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 130, 90));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 170, 180, 170));

        jPanel5.setBackground(new java.awt.Color(153, 255, 153));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_total_rentals.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jPanel5.add(lbl_total_rentals, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, 80, 60));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/totally.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 110, 100));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 170, 190, 170));

        jPanel6.setBackground(new java.awt.Color(255, 255, 153));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_latest_car.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jPanel6.add(lbl_latest_car, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, 120, 50));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sign.png"))); // NOI18N
        jPanel6.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 110, 100));

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 170, 190, 170));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setText("Curent Status");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 140, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel2.setText("Total Rentals");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, -1, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel3.setText("Latest Car");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 140, -1, -1));

        jPanel7.setBackground(new java.awt.Color(204, 204, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delivery (2).png"))); // NOI18N
        jPanel7.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 170, 80));
        jPanel7.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 80, 50));

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 400, 180, 170));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel10.setText("Return Car");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 370, -1, -1));

        jPanel8.setBackground(new java.awt.Color(255, 51, 0));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        jPanel8.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 180, 140));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 400, 180, 170));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel11.setText("Logout");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 370, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 922, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
   main.Session sess = main.Session.getInstance();
    
    if (sess.getEmail() == null) {
        JOptionPane.showMessageDialog(this, "Security Alert: Please log in first!");
        new main.Login().setVisible(true);
        this.dispose();
        return;
    }

    // Siguruha nga dili null ang Role para dili mo-crash sa equalsIgnoreCase
    String role = (sess.getU_role() != null) ? sess.getU_role().trim() : "";
    
    if (role.equalsIgnoreCase("Admin")) {
        new Admin.Admindashboard().setVisible(true);
        this.dispose();
    
        }
// TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new Userdashboard().setVisible(true);
        this.dispose(); // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       new userbookacar().setVisible(true);
        this.dispose(); 
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new userbookingdetails().setVisible(true);
        this.dispose(); 
// TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
      new profileforuser().setVisible(true);
        this.dispose(); 
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
       new returncar().setVisible(true);
        this.dispose(); 
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        new landingpage().setVisible(true);
        this.dispose();   // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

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
            java.util.logging.Logger.getLogger(Userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Userdashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lbl_latest_car;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel lbl_total_rentals;
    // End of variables declaration//GEN-END:variables

    

}
