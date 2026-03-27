/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Admin;

/**
 *
 * @author Jingkie
 */
public class Reports extends javax.swing.JFrame {
config.config cfg = new config.config();
    /**
     * Creates new form Reports
     */
    public Reports() {
        initComponents();
       // 1. STYLE BUTTONS (I-apply ang hover effect nga walay sapaw)
    javax.swing.JButton[] reportButtons = {btn_search, jButton1, jButton2};
    for (javax.swing.JButton btn : reportButtons) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true); // Siguroha nga opaque para sa solid color
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setBackground(new java.awt.Color(255, 204, 153)); // Original Peach

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new java.awt.Color(255, 153, 51)); // Darker Peach
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new java.awt.Color(255, 204, 153)); // Balik Original
            }
        });
    }

        displayReports();
        setupTableDesign();
    }
    
// 1. Method para mo-load sa data sa Table
public void displayReports() {
    try {
        // SQL query para sa 'Returned' lang
        String sql = "SELECT r.r_id, u.name, c.car_name, r.total_fee, r.start_date, c.image_path "
                   + "FROM tbl_rentals r "
                   + "JOIN tbl_user u ON r.u_id = u.u_id " 
                   + "JOIN tbl_cars c ON r.car_id = c.car_id "
                   + "WHERE r.r_status = 'Returned' "
                   + "ORDER BY r.r_id DESC";
        
        cfg.displayData(sql, tbl_reports);
        
        // Tawgon ang method nga atong gi-add sa taas
        setupTableModel(); 
        calculateTotal(); 
        
    } catch (Exception e) {
        System.out.println("Display Error: " + e.getMessage());
    }
}
private void setupTableDesign() {
    // 1. Basic Table Settings
    tbl_reports.setShowGrid(false);
    tbl_reports.setIntercellSpacing(new java.awt.Dimension(0, 0));
    tbl_reports.setRowHeight(65); // Gidakoan para sa image preview
    
    // 2. Header Style (Kini ang sa taas nga bahin sa table)
    tbl_reports.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
    tbl_reports.getTableHeader().setBackground(new java.awt.Color(255, 204, 153)); // Peach Header
    tbl_reports.getTableHeader().setForeground(java.awt.Color.BLACK);
    tbl_reports.getTableHeader().setReorderingAllowed(false);

    // 3. Row and Text Formatting
    tbl_reports.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            // Padding para sa text (dili dikit sa kilid)
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
            setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

            // Kolor para sa Income Column (Index 3)
            if (column == 3) { 
                c.setForeground(new java.awt.Color(0, 120, 0)); // Dark Green para sa kwarta
                c.setFont(c.getFont().deriveFont(java.awt.Font.BOLD));
            } else {
                c.setForeground(java.awt.Color.BLACK);
            }

            // Alternate Row Colors (Puti ug Gray)
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(245, 245, 245));
            } else {
                c.setBackground(new java.awt.Color(255, 229, 204)); // Kolor kon i-click ang row
            }
            
            return c;
        }
    });

    // 4. I-adjust ang gilapdon sa mga Columns
    if (tbl_reports.getColumnModel().getColumnCount() > 0) {
        tbl_reports.getColumnModel().getColumn(0).setPreferredWidth(30);  // ID
        tbl_reports.getColumnModel().getColumn(1).setPreferredWidth(150); // Customer
        tbl_reports.getColumnModel().getColumn(2).setPreferredWidth(120); // Car
        tbl_reports.getColumnModel().getColumn(3).setPreferredWidth(80);  // Income
        tbl_reports.getColumnModel().getColumn(4).setPreferredWidth(100); // Date
        tbl_reports.getColumnModel().getColumn(5).setPreferredWidth(100); // Preview
    }
}
private void setupTableModel() {
    // Kuhaon ang karaan nga model
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tbl_reports.getModel();
    
    // Himoon ang bag-ong model nga naay saktong Column Names
    javax.swing.table.DefaultTableModel newModel = new javax.swing.table.DefaultTableModel(
        model.getDataVector(), 
        new java.util.Vector<>(java.util.Arrays.asList("ID", "Customer", "Car", "Income", "Date", "Preview"))
    ) {
        @Override
        public Class<?> getColumnClass(int column) {
            // Index 5 ang Preview/Image column
            return (column == 5) ? javax.swing.Icon.class : Object.class;
        }

        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Dili ma-edit ang table
        }
    };
    
    tbl_reports.setModel(newModel);
    tbl_reports.setRowHeight(65); // Para klaro ang picture
    setImageColumn(tbl_reports, 5); // I-apply ang image renderer
    setupTableDesign(); // I-apply ang colors ug fonts
}

private void calculateTotal() {
    double total = 0;
    for (int i = 0; i < tbl_reports.getRowCount(); i++) {
        try {
            Object val = tbl_reports.getValueAt(i, 3);
            if (val != null) {
                // Limpyohan ang string (tangtangon ang PHP, comma, spaces)
                String cleanVal = val.toString().replaceAll("[^0-9.]", "");
                if (!cleanVal.isEmpty()) {
                    total += Double.parseDouble(cleanVal);
                }
            }
        } catch (Exception e) { }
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
                    javax.swing.ImageIcon icon = new javax.swing.ImageIcon(value.toString());
                    java.awt.Image img = icon.getImage().getScaledInstance(90, 55, java.awt.Image.SCALE_SMOOTH);
                    label.setIcon(new javax.swing.ImageIcon(img));
                } catch (Exception e) {
                    label.setText("No Image");
                }
            } else {
                label.setText("No Path");
            }

            if (isSelected) {
                label.setOpaque(true);
                label.setBackground(table.getSelectionBackground());
            }
            return label;
        }
    });
}

private void searchData(String searchTxt) {
    try {
        String sql = "SELECT r.r_id, u.name, c.car_name, r.total_fee, r.start_date, c.image_path "
                   + "FROM tbl_rentals r "
                   + "JOIN tbl_user u ON r.u_id = u.u_id " 
                   + "JOIN tbl_cars c ON r.car_id = c.car_id "
                   + "WHERE r.r_status = 'Returned' AND (u.name LIKE '%" + searchTxt + "%' OR c.car_name LIKE '%" + searchTxt + "%')";

        cfg.displayData(sql, tbl_reports);
        
        // Tawgon sab diri para dili mawala ang formatting
        setupTableModel();
        calculateTotal();

    } catch (Exception e) {
        System.out.println("Search Error: " + e.getMessage());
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
        jPanel4 = new javax.swing.JPanel();
        btn_search = new javax.swing.JButton();
        txt_search = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_reports = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("REPORTS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(348, 39, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1010, 130));

        jPanel3.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 140, 360));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_search.setBackground(new java.awt.Color(255, 204, 153));
        btn_search.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_search.setText("Search");
        btn_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_searchActionPerformed(evt);
            }
        });
        jPanel4.add(btn_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 20, -1, -1));

        txt_search.setBackground(new java.awt.Color(240, 240, 240));
        txt_search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_searchKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_searchKeyReleased(evt);
            }
        });
        jPanel4.add(txt_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, 130, 30));

        tbl_reports.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbl_reports.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_reportsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_reports);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 500, 240));

        jButton2.setBackground(new java.awt.Color(255, 204, 153));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("Back");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 270, 90, 40));
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 240, 200));

        jButton1.setBackground(new java.awt.Color(255, 204, 153));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Print");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 270, 90, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 870, 330));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_searchActionPerformed
      String searchTxt = txt_search.getText().trim();
    String sql = "SELECT r.r_id AS 'ID', u.name AS 'Customer', c.car_name AS 'Car', "
               + "r.total_fee AS 'Income', r.start_date AS 'Date' "
               + "FROM tbl_rentals r "
               + "JOIN tbl_user u ON r.u_id = u.u_id " 
               + "JOIN tbl_cars c ON r.car_id = c.car_id "
               + "WHERE r.r_status = 'Approved' AND "
               + "(u.name LIKE '%" + searchTxt + "%' OR c.car_name LIKE '%" + searchTxt + "%')";
    
    cfg.displayData(sql, tbl_reports);
    calculateTotal();
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_searchActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    try {
        tbl_reports.print(javax.swing.JTable.PrintMode.FIT_WIDTH, 
            new java.text.MessageFormat("SALES REPORT"), 
            new java.text.MessageFormat("Page {0}"));
    } catch (Exception e) {
        System.out.println("Print Error: " + e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
          
        new Admindashboard().setVisible(true);
    this.dispose();// TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txt_searchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_searchKeyPressed
 searchData(txt_search.getText().trim());
    }//GEN-LAST:event_txt_searchKeyPressed

    private void tbl_reportsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_reportsMouseClicked
   int row = tbl_reports.getSelectedRow();
    if (row != -1) {
        Object path = tbl_reports.getModel().getValueAt(row, 5); // Siguroha nga index 5
        if (path != null && !path.toString().isEmpty()) {
            try {
                javax.swing.ImageIcon icon = new javax.swing.ImageIcon(path.toString());
                java.awt.Image img = icon.getImage().getScaledInstance(jLabel3.getWidth(), jLabel3.getHeight(), java.awt.Image.SCALE_SMOOTH);
                jLabel3.setIcon(new javax.swing.ImageIcon(img));
                jLabel3.setText(""); 
            } catch (Exception e) {
                jLabel3.setIcon(null);
                jLabel3.setText("No Image");
            }
        }
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_tbl_reportsMouseClicked

    private void txt_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_searchKeyReleased
searchData(txt_search.getText().trim());
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_searchKeyReleased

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
            java.util.logging.Logger.getLogger(Reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Reports().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_search;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl_reports;
    private javax.swing.JTextField txt_search;
    // End of variables declaration//GEN-END:variables
}
