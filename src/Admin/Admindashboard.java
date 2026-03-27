/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

import Users.userbookacar;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JOptionPane;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.geom.Ellipse2D;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import javax.swing.JButton;
import main.landingpage;
/**
 *
 * @author USER34
 */
public class Admindashboard extends javax.swing.JFrame {
config.config cfg = new config.config();
    /**
     * Creates new form usersTablke
     */
    public Admindashboard() {
       initComponents();
     // I-apply ang hover style
    styleButton(jButton1); 
    styleButton(jButton2);   
    styleButton(jButton3);   
    styleButton(jButton4);     
    styleButton(jButton5);
    styleButton(jButton6);
    styleButton(jButton7);
    displayDashboardStats();
    // 2. Profile setup
    setupAdminProfile();
    // 3. KINI DAPAT ANG PINAKA-ULAHI para ma-apply sa tanang labels
    setupClickableCards();
    
    // Style buttons
  

    }
private void styleButton(javax.swing.JButton btn) {
    // 1. Basic Properties para mawala ang karaan nga hitsura sa button
    btn.setBorderPainted(false);
    btn.setContentAreaFilled(false);
    btn.setFocusPainted(false);
    btn.setOpaque(false); // Siguradohon nga transparent sa sugod
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    
    // 2. Alignment ug Font
    btn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    btn.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
    btn.setForeground(java.awt.Color.BLACK);
    
    // Padding sa left para dili pilit sa kilid ang text
    btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 25, 0, 0));

    // 3. Mouse Hover Logic
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            btn.setOpaque(true);
            btn.setBackground(new java.awt.Color(255, 225, 190)); // Light Orange Hover
            btn.setForeground(new java.awt.Color(204, 102, 0));   // Dark Orange Text
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            btn.setOpaque(false);
            btn.setForeground(java.awt.Color.BLACK); // Balik sa orihinal
        }
    });
}
 private void setupClickableCards() {
        // Card 1: Total Users
        configureCard(card_users, new java.awt.Color(153, 255, 255), () -> {
            new usermanagement().setVisible(true);
            this.dispose();
        });

        // Card 2: Pending Bookings
        configureCard(card_pending, new java.awt.Color(255, 51, 51), () -> {
            new Bookings().setVisible(true); 
            this.dispose();
        });

        // Card 3: Earnings
        configureCard(card_earnings, new java.awt.Color(153, 255, 153), () -> {
            new Reports().setVisible(true); 
            this.dispose();
        });

        // Card 4: Car Management
        configureCard(card_cars, new java.awt.Color(255, 204, 204), () -> {
            new carmanagement().setVisible(true);
            this.dispose();
        });

        // Card 5: Returns
        configureCard(card_returns, new java.awt.Color(204, 204, 255), () -> {
            new ReturnCar().setVisible(true);
            this.dispose();
        });

        // CARD 6: LOGOUT (Pareha sa User Dashboard)
        configureCard(jPanel6, new java.awt.Color(255, 102, 102), () -> {
            handleLogout();
        });
    }

    // Kini ang mo-handle sa Logout nga naay confirmation
    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Do you want to logout?", "Logout Confirmation", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Balik sa Landing Page
            new landingpage().setVisible(true);
            this.dispose();
        }
    }
 
private void configureCard(javax.swing.JPanel panel, java.awt.Color color, Runnable action) {
    panel.setBackground(color);
    panel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    java.awt.event.MouseAdapter cardAdapter = new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            action.run();
        }
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            // Imbes nga darker(), atong gamitan og custom RGB para "mo-pop" ang color
            panel.setBackground(color.brighter()); 
            // Optional: Pwede nimo butangan og border para klaro nga na-select
            panel.setBorder(javax.swing.BorderFactory.createLineBorder(Color.WHITE, 1));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            panel.setBackground(color);
            panel.setBorder(null);
        }
    };

    panel.addMouseListener(cardAdapter);
    for (java.awt.Component c : panel.getComponents()) {
        c.addMouseListener(cardAdapter);
    }
}
 private void setupAdminProfile() {
    main.Session sess = main.Session.getInstance();
    
    // 1. I-set ang ngalan sa Admin
    if (sess.getName() != null) {
        lbl_admin_name.setText(sess.getName());
    }

    // 2. I-load ang Circle Image (naay placeholder kon null)
    String imagePath = sess.getProfileImage();
    
    try {
        if (imagePath != null && !imagePath.isEmpty() && new File(imagePath).exists()) {
            // Kon naay picture sa database
            lbl_admin_icon.setIcon(getCircleImage(imagePath, 80, 80));
        } else {
            // KON WALAY PICTURE: Gamit ang default tao-tao icon
            java.net.URL defaultImgUrl = getClass().getResource("/images/default_user.png");
            if (defaultImgUrl != null) {
                ImageIcon defaultIcon = new ImageIcon(new ImageIcon(defaultImgUrl).getImage()
                                        .getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH));
                lbl_admin_icon.setIcon(defaultIcon);
            } else {
                lbl_admin_icon.setText("No Pic"); // Backup text
            }
        }
    } catch (Exception e) {
        System.out.println("Admin Profile Image Error: " + e.getMessage());
    }

    // 3. Himoon nga clickable ang icon
    lbl_admin_icon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    lbl_admin_icon.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new profileforadmin().setVisible(true);
            dispose(); 
        }
    });
}
 private ImageIcon getCircleImage(String path, int width, int height) {
        try {
            BufferedImage master = ImageIO.read(new File(path));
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
            return new ImageIcon(new ImageIcon(getClass().getResource("/images/default_user.png"))
                    .getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH));
        }
    }
 
public void displayDashboardStats() {
    try {
        // 1. Total Users
        String totalUsers = cfg.getSingleValue("SELECT COUNT(*) FROM tbl_user");
        lbl_total.setText((totalUsers == null || totalUsers.isEmpty()) ? "0" : totalUsers);

        // 2. Pending Bookings (Mao ni ang mga bag-ong abot nga booking)
        String pending = cfg.getSingleValue("SELECT COUNT(*) FROM tbl_rentals WHERE r_status = 'Pending'");
        lbl_pending.setText((pending == null || pending.isEmpty()) ? "0" : pending);

        // 3. Total Earnings (Sum sa tanang rentals nga 'Returned' na)
        // Gigamit nato ang 'Returned' kay mao man ang status sa imong ReturnCar.java
        String earnings = cfg.getSingleValue("SELECT SUM(total_fee) FROM tbl_rentals WHERE r_status = 'Returned'");
        
        if (earnings == null || earnings.equals("null") || earnings.isEmpty() || earnings.equals("0")) {
            lbl_earnings.setText("₱0.00");
        } else {
            try {
                double amount = Double.parseDouble(earnings);
                // I-format nato para naay comma (e.g., 1,500.00)
                java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");
                lbl_earnings.setText("₱" + df.format(amount));
            } catch (NumberFormatException e) {
                lbl_earnings.setText("₱" + earnings);
            }
        }
        
        // 4. Total Cars (Tanang sakyanan nimo sa inventory)
        String totalCars = cfg.getSingleValue("SELECT COUNT(*) FROM tbl_cars");
        lbl_total_cars.setText((totalCars == null || totalCars.isEmpty()) ? "0" : totalCars);

        // 5. Returned Count (Pila na kabuok sakyanan ang na-uli na/human na)
        String returns = cfg.getSingleValue("SELECT COUNT(*) FROM tbl_rentals WHERE r_status = 'Returned'");
        lbl_return_count.setText((returns == null || returns.isEmpty()) ? "0" : returns);

    } catch (Exception e) {
        System.out.println("Dashboard Stats Error: " + e.getMessage());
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

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbl_admin_icon = new javax.swing.JLabel();
        lbl_admin_name = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        card_earnings = new javax.swing.JPanel();
        lbl_earnings = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        card_pending = new javax.swing.JPanel();
        lbl_pending = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        card_users = new javax.swing.JPanel();
        lbl_total = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        card_cars = new javax.swing.JPanel();
        lbl_total_cars = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        card_returns = new javax.swing.JPanel();
        lbl_return_count = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Users");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 100, 30));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Cars");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 100, 30));

        jButton3.setBackground(new java.awt.Color(255, 204, 153));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("Bookings");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 100, 40));

        jButton4.setBackground(new java.awt.Color(255, 204, 153));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton4.setText("Reports");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 100, 40));

        jButton5.setBackground(new java.awt.Color(255, 204, 153));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton5.setText("Profile");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 100, 30));

        jButton6.setBackground(new java.awt.Color(255, 204, 153));
        jButton6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton6.setText("Return Cars");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, -1, 30));

        jButton7.setBackground(new java.awt.Color(255, 204, 153));
        jButton7.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton7.setText("Logout");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 375, 100, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 160, 430));

        jPanel4.setBackground(new java.awt.Color(255, 255, 204));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("ADMIN DASHBOARD");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, -1, -1));
        jPanel4.add(lbl_admin_icon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 80, 50));
        jPanel4.add(lbl_admin_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 90, 20));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 100));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        card_earnings.setBackground(new java.awt.Color(153, 255, 153));
        card_earnings.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_earnings.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        card_earnings.add(lbl_earnings, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 80, 130, 70));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/total.png"))); // NOI18N
        card_earnings.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 100, 110));

        jPanel5.add(card_earnings, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 50, 230, 150));

        card_pending.setBackground(new java.awt.Color(255, 51, 51));
        card_pending.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_pending.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        card_pending.add(lbl_pending, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 110, 50));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/pending.png"))); // NOI18N
        card_pending.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 100, 100));

        jPanel5.add(card_pending, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 50, 230, 150));

        card_users.setBackground(new java.awt.Color(153, 255, 255));
        card_users.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_total.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        card_users.add(lbl_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 100, 70, 50));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/total users.png"))); // NOI18N
        card_users.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 110, 90));

        jPanel5.add(card_users, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 200, 150));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel3.setText("PENDING BOOKINGS");
        jPanel5.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel2.setText("TOTAL USERS");
        jPanel5.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, -1, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel4.setText("TOTAL EARNINGS");
        jPanel5.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 20, -1, 30));

        card_cars.setBackground(new java.awt.Color(255, 204, 204));
        card_cars.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_total_cars.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        card_cars.add(lbl_total_cars, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, 160, 30));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/car (2).png"))); // NOI18N
        card_cars.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 160, 80));

        jPanel5.add(card_cars, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 200, 150));

        card_returns.setBackground(new java.awt.Color(204, 204, 255));
        card_returns.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_return_count.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        card_returns.add(lbl_return_count, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 100, 30));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delivery (2).png"))); // NOI18N
        card_returns.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 190, 70));

        jPanel5.add(card_returns, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 260, 230, 150));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel10.setText("Cars");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 222, 110, 30));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel11.setText("Return Cars");
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 220, -1, 40));

        jPanel6.setBackground(new java.awt.Color(255, 102, 102));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        jPanel6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 190, 140));

        jPanel5.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 260, 220, 150));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel12.setText("Logout");
        jPanel5.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 230, -1, -1));

        jPanel2.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 90, 750, 440));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 910, 530));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 new usermanagement().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        new carmanagement().setVisible(true);
        this.dispose(); 
// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new Bookings().setVisible(true);
        this.dispose(); 
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
          new Reports().setVisible(true);
        this.dispose(); 
// TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
          new profileforadmin().setVisible(true);
        this.dispose(); // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        new ReturnCar().setVisible(true);
        this.dispose(); 
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
         new landingpage().setVisible(true);
        this.dispose();  // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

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
            java.util.logging.Logger.getLogger(Admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new Admindashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel card_cars;
    private javax.swing.JPanel card_earnings;
    private javax.swing.JPanel card_pending;
    private javax.swing.JPanel card_returns;
    private javax.swing.JPanel card_users;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JLabel lbl_admin_icon;
    private javax.swing.JLabel lbl_admin_name;
    private javax.swing.JLabel lbl_earnings;
    private javax.swing.JLabel lbl_pending;
    private javax.swing.JLabel lbl_return_count;
    private javax.swing.JLabel lbl_total;
    private javax.swing.JLabel lbl_total_cars;
    // End of variables declaration//GEN-END:variables
}
