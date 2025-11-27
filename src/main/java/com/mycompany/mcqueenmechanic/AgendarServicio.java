
package com.mycompany.mcqueenmechanic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import javax.swing.JOptionPane;

public class AgendarServicio extends javax.swing.JFrame {

    private int userId;
    
    public AgendarServicio() {
        initComponents();
    }
    
    public AgendarServicio(int userId) {
        initComponents(); 
        this.userId = userId;
        
        
        txtUserName.setText(obtenerUsuarioNombre(this.userId));
    }
    
    private String obtenerUsuarioNombre(int id){
        String sql = "SELECT username FROM users WHERE id = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) { 
                return rs.getString("username");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
        }
        return null;
        
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtUserName = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        yearField = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        descriptionField = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        dcDate = new com.toedter.calendar.JDateChooser();
        btnModificar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        brandField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(800, 600));
        setMinimumSize(new java.awt.Dimension(800, 600));
        setPreferredSize(new java.awt.Dimension(800, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtUserName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUserName.setText("nombreUsuario");
        getContentPane().add(txtUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 100, 110, 20));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Cliente:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 61, -1));
        getContentPane().add(yearField, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 210, 190, 40));

        jPanel1.setBackground(new java.awt.Color(133, 54, 54));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(133, 54, 54));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Agendar Servicio");
        jLabel3.setToolTipText("");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 0, 460, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 70));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Año");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 220, 60, 30));

        descriptionField.setColumns(20);
        descriptionField.setRows(5);
        jScrollPane1.setViewportView(descriptionField);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 300, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setText("Descripción");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 280, 160, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setText("Fecha");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 440, 160, 30));

        dcDate.setDateFormatString("d MMM y HH:mm:ss");
        getContentPane().add(dcDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, 140, 30));

        btnModificar.setBackground(new java.awt.Color(102, 178, 110));
        btnModificar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(243, 243, 243));
        btnModificar.setText("Agendar");
        btnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnModificarMouseClicked(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 500, 160, 40));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Marca");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 160, 100, 30));
        getContentPane().add(brandField, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 160, 190, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnModificarMouseClicked
       agendarCita();
    }//GEN-LAST:event_btnModificarMouseClicked

    private void agendarCita(){                                        
        String brand = brandField.getText();
        String year = yearField.getText();
        String description = descriptionField.getText();
        Date mFecha = dcDate.getDate(); 

        // 2. Validaciones
        if ( brand.isEmpty() || year.isEmpty() || description.isEmpty() || mFecha == null) {
            JOptionPane.showMessageDialog(this, "Por favor llena todos los campos");
            return;
        }

        long tiempo = mFecha.getTime();
        java.sql.Timestamp fechaSQL = new java.sql.Timestamp(tiempo); 
        
        // Variable para guardar el ID que nos dará la base de datos
        int vehicleIdGenerado = -1;

        // 3. INICIO DE OPERACIONES CON BASE DE DATOS
        // Usamos una sola conexión para ambas operaciones
        try (Connection conn = Conexion.getConexion()) {
            
            // --- PASO A: INSERTAR EL VEHÍCULO Y PEDIR EL ID ---
            String sqlVehiculo = "INSERT INTO vehicles (user_id, brand, year) VALUES (?, ?, ?)";
            
            // IMPORTANTE: Agregamos Statement.RETURN_GENERATED_KEYS
            PreparedStatement pstVehiculo = conn.prepareStatement(sqlVehiculo, java.sql.Statement.RETURN_GENERATED_KEYS);
            
            pstVehiculo.setInt(1, this.userId);      
            pstVehiculo.setString(2, brand);
            pstVehiculo.setString(3, year);  

            int filasVehiculo = pstVehiculo.executeUpdate();
            
            if (filasVehiculo > 0) {
                // Recuperamos el ID generado
                ResultSet rsKeys = pstVehiculo.getGeneratedKeys();
                if (rsKeys.next()) {
                    vehicleIdGenerado = rsKeys.getInt(1); // Obtenemos el ID de la columna 1
                    System.out.println("ID del vehículo creado: " + vehicleIdGenerado);
                }
            }
            pstVehiculo.close(); // Cerramos el statement del vehículo

            
            // --- PASO B: INSERTAR LA CITA USANDO EL ID OBTENIDO ---
            if (vehicleIdGenerado != -1) {
                String sqlCita = "INSERT INTO appointments (user_id, vehicle_id, description, date) VALUES (?, ?, ?, ?)";
                
                PreparedStatement pstCita = conn.prepareStatement(sqlCita);
                pstCita.setInt(1, this.userId);      
                pstCita.setInt(2, vehicleIdGenerado); // <--- AQUÍ USAMOS EL ID RECUPERADO
                pstCita.setString(3, description);
                pstCita.setTimestamp(4, fechaSQL);   

                int filasCita = pstCita.executeUpdate();
                
                if (filasCita > 0) {
                    JOptionPane.showMessageDialog(this, "¡Cita agendada con éxito!");
                    // Opcional: Limpiar campos o cerrar ventana
                    // this.dispose();
                }
                pstCita.close();
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se pudo registrar el vehículo, intenta de nuevo.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    
    }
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
            java.util.logging.Logger.getLogger(AgendarServicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AgendarServicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AgendarServicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AgendarServicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AgendarServicio().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField brandField;
    private javax.swing.JButton btnModificar;
    private com.toedter.calendar.JDateChooser dcDate;
    private javax.swing.JTextArea descriptionField;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel txtUserName;
    private javax.swing.JTextField yearField;
    // End of variables declaration//GEN-END:variables
}
