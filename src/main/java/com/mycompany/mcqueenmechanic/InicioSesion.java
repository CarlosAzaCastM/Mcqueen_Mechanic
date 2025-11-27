
package com.mycompany.mcqueenmechanic;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class InicioSesion extends javax.swing.JFrame {

    
    public InicioSesion() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        bgImg = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        passwordField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        btnInicioSesion = new javax.swing.JButton();
        btnRegistro = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 204, 153));
        setMaximumSize(new java.awt.Dimension(800, 600));
        setMinimumSize(new java.awt.Dimension(800, 600));
        setPreferredSize(new java.awt.Dimension(800, 600));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(133, 54, 54));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(133, 54, 54));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mcqueen Mechanic");
        jLabel1.setToolTipText("");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, 460, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 100));

        bgImg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(236, 236, 236));
        jLabel2.setText("Contraseña");
        bgImg.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, 140, -1));

        passwordField.setBackground(new java.awt.Color(151, 190, 167));
        passwordField.setForeground(new java.awt.Color(51, 51, 51));
        bgImg.add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 230, 440, 50));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(236, 236, 236));
        jLabel3.setText("Nombre");
        bgImg.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 50, 100, -1));

        nameField.setBackground(new java.awt.Color(151, 190, 167));
        nameField.setForeground(new java.awt.Color(51, 51, 51));
        bgImg.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 100, 440, 50));

        btnInicioSesion.setBackground(new java.awt.Color(102, 178, 110));
        btnInicioSesion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInicioSesion.setForeground(new java.awt.Color(232, 232, 232));
        btnInicioSesion.setText("Inicio Sesion");
        btnInicioSesion.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnInicioSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnInicioSesionMouseClicked(evt);
            }
        });
        bgImg.add(btnInicioSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 310, 160, 40));

        btnRegistro.setBackground(new java.awt.Color(151, 190, 167));
        btnRegistro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRegistro.setForeground(new java.awt.Color(232, 232, 232));
        btnRegistro.setText("Registrarte");
        btnRegistro.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnRegistro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnRegistroMouseClicked(evt);
            }
        });
        bgImg.add(btnRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 360, 160, 40));

        jLabel4.setIcon(new javax.swing.ImageIcon("C:\\Users\\carlc\\Desktop\\todo\\ApacheProjects\\McqueenMechanic\\src\\main\\java\\com\\mycompany\\mcqueenmechanic\\imgs\\taller.jpg")); // NOI18N
        bgImg.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, -1, 410));

        getContentPane().add(bgImg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 800, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInicioSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInicioSesionMouseClicked
        validarLogin();
    }//GEN-LAST:event_btnInicioSesionMouseClicked

    private void btnRegistroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnRegistroMouseClicked
        Registro ventanaRegistro = new Registro();
        ventanaRegistro.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRegistroMouseClicked

    private void validarLogin() {
        String usuario = nameField.getText();
        String password = passwordField.getText();

        // Validamos que no estén vacíos
        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa usuario y contraseña");
            return;
        }

        // Consulta SQL: Seleccionamos el ROL si el usuario y contraseña coinciden
        String sql = "SELECT role, id FROM users WHERE username = ? AND password = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, usuario);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                // SI ENTRA AQUÍ, ES QUE EL USUARIO EXISTE
                String rolEncontrado = rs.getString("role");
                int idEncontrado = rs.getInt("id");

                JOptionPane.showMessageDialog(this, "Bienvenido " + usuario + " (" + rolEncontrado + ")");

                // --- AQUÍ ABRIMOS LA VENTANA PRINCIPAL ---
                // Suponiendo que tu ventana principal se llama "Cola" (la que arreglamos antes)
                Menu ventanaPrincipal = new Menu(idEncontrado, rolEncontrado); 
                ventanaPrincipal.setVisible(true);

                // Cerramos la ventana de login
                this.dispose();

            } else {
                // SI NO ENTRA, ES QUE LOS DATOS ESTÁN MAL
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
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
            java.util.logging.Logger.getLogger(InicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(InicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(InicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(InicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new InicioSesion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bgImg;
    private javax.swing.JButton btnInicioSesion;
    private javax.swing.JButton btnRegistro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField nameField;
    private javax.swing.JTextField passwordField;
    // End of variables declaration//GEN-END:variables
}
