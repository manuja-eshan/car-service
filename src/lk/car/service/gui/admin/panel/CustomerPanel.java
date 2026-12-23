/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.car.service.gui.admin.panel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import lk.car.service.report.Invoice;
import lk.car.service.validation.Validator;

/**
 *
 * @author Shanuka Vishwajith
 */
public class CustomerPanel extends javax.swing.JPanel {

    private final HashMap<String, Integer> vehicleTypeMap;
    private final HashMap<String, Integer> washTypeMap;

    /**
     * Creates new form CustomerPanel
     */
    public CustomerPanel() {
        initComponents();
        this.vehicleTypeMap = new HashMap<>();
        this.washTypeMap = new HashMap<>();
        loadVehicleType();
        loadWashType();
    }

    private ResultSet searchData(String query) {
        ResultSet rs = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/carwash",
                    "root",
                    "c5s3895b4@?");
            Statement smt = c.createStatement();
            rs = smt.executeQuery(query);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    private void loadVehicleType() {
        try {
            ResultSet rs = searchData("SELECT * FROM `vehicletype`");
            Vector<String> categories = new Vector();
            categories.add("Select Vehicle Type");
            vehicleTypeMap.put("Select Type", 0);
            while (rs.next()) {
                String TypeName = rs.getString("TypeName");
                vehicleTypeMap.put(TypeName, rs.getInt("TypeId"));
                categories.add(TypeName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(categories);
            jComboBox1.setModel(dcm);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadWashType() {
        try {
            ResultSet rs = searchData("SELECT * FROM `wash`");
            Vector<String> categories = new Vector();
            categories.add("Select Wash Type");
            washTypeMap.put("Select Type", 0);
            while (rs.next()) {
                String TypeName = rs.getString("WashName");
                washTypeMap.put(TypeName, rs.getInt("WashId"));
                categories.add(TypeName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(categories);
            jComboBox2.setModel(dcm);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        customerNameInput.setText("");
        phoneNoInput.setText("");
        jComboBox1.setSelectedIndex(0);
        vehicleNoInput.setText("");
        jComboBox2.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        customerNameInput = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        phoneNoInput = new javax.swing.JTextField();
        vehicleNoInput = new javax.swing.JTextField();
        jComboBox2 = new javax.swing.JComboBox<>();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setBackground(new java.awt.Color(102, 153, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("CUSTOMER");
        jLabel2.setOpaque(true);

        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Vehicle No");

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Customer Name");

        customerNameInput.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Phone No");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Vehicle Type");

        jButton1.setBackground(new java.awt.Color(0, 51, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Register And Wash");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Wash Type");

        phoneNoInput.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        vehicleNoInput.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(customerNameInput, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 193, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneNoInput, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(vehicleNoInput, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(184, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(phoneNoInput, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                    .addComponent(customerNameInput))
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(vehicleNoInput, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jButton1)
                .addContainerGap(143, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String customerName = customerNameInput.getText().trim();
        String phoneNo = phoneNoInput.getText().trim().toString();
        String vehicleType = jComboBox1.getSelectedItem().toString();
        String vehicleNo = vehicleNoInput.getText().trim();
        String washType = jComboBox2.getSelectedItem().toString();
        LocalDateTime now = LocalDateTime.now();

        if (customerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer Name can not be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if ("Select Vehicle Type".equals(vehicleType)) {
            JOptionPane.showMessageDialog(this, "Please Select Vehicle Type", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if ("Select Wash Type".equals(washType)) {
            JOptionPane.showMessageDialog(this, "Please Select Wash Type", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if (vehicleNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vehicle No can not be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if (!Validator.isMobileValid(phoneNo)) {
            return;
        } else {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/carwash", "root", "c5s3895b4@?");
                Statement statement = c.createStatement();
                ResultSet rs = statement.executeQuery("SELECT `PhoneNo` FROM `customer` WHERE `PhoneNo` = '" + phoneNo + "' AND `VehicleNo` = '" + vehicleNo + "'");

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "This Customer is already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    ResultSet rs1 = statement.executeQuery("SELECT `TypeId` FROM `vehicletype` WHERE `TypeName` = '" + vehicleType + "'");
                    if (rs1.next()) {
                        int vehicleTypeId = rs1.getInt("TypeId");

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        String formattedDateTime = now.format(formatter);
                        ResultSet rs2 = statement.executeQuery("SELECT `WashId` FROM `wash` WHERE `WashName` = '" + washType + "' ");
                        if (rs2.next()) {
                            int washTypeId = rs2.getInt("WashId");                         
                            statement.executeUpdate("INSERT INTO `customer`(`CustomerName`,`PhoneNo`,`VehicleNo`,`Date`,`VehicleType_TypeId`,`Wash_WashId`)"
                                    + "VALUES('" + customerName + "','" + phoneNo + "','" + vehicleNo + "','" + formattedDateTime + "','" + vehicleTypeId + "','" + washTypeId + "')");
                            JOptionPane.showMessageDialog(this, "Customer Resgistration Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                            clearForm();

                            ResultSet rs3 = statement.executeQuery("SELECT `Price` FROM `washprice` WHERE `Wash_WashId` = '" + washTypeId + "' AND `VehicleType_TypeId` = '" + vehicleTypeId + "'");
                            String price = "0";
                            if (rs3.next()) {
                                price = rs3.getString("Price");
                            }

                            Invoice invoice = new Invoice(null, true);
                            invoice.setInvoiceData(customerName, phoneNo, vehicleNo, formattedDateTime, washType, price);
                            invoice.setVisible(true);
                        }
                    }
                }
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField customerNameInput;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField phoneNoInput;
    private javax.swing.JTextField vehicleNoInput;
    // End of variables declaration//GEN-END:variables
}
