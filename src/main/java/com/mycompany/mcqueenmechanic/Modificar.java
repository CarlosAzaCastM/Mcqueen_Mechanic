package com.mycompany.mcqueenmechanic;

import java.awt.Image;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Modificar extends javax.swing.JFrame {
    
    // Ruta de tu imagen
    private String imgOjo = "C:\\Users\\carlc\\Desktop\\todo\\ApacheProjects\\McqueenMechanic\\src\\main\\java\\com\\mycompany\\mcqueenmechanic\\imgs\\ojo.png";
    
    private int currentUserId;
    private Queue<CitaInfo> colaDeCitas = new LinkedList<>();

    // 1. MODIFICAMOS LA CLASE PARA GUARDAR EL ID DE LA CITA
    private class CitaInfo {
        int idUsuario;
        int idCita; // Nuevo campo
        String textoMostrar;
        
        public CitaInfo(int idUsuario, int idCita, String texto) {
            this.idUsuario = idUsuario;
            this.idCita = idCita;
            this.textoMostrar = texto;
        }
    }
    
    public Modificar() {
        initComponents();
        this.currentUserId = -1; 
        cargarDatosDesdeBD();
        generarFilasDesdeCola();
    }
    
    public Modificar(int userId) {
        initComponents();
        this.currentUserId = userId;
        cargarDatosDesdeBD();
        generarFilasDesdeCola();
    }
    
    private void cargarDatosDesdeBD() {
        // 2. MODIFICAMOS LA CONSULTA PARA TRAER EL ID DE LA CITA (a.appointment_id)
        // Nota: Asumo que tu llave primaria en appointments se llama appointment_id o id.
        // Si se llama diferente, cambia "a.appointment_id" por el nombre correcto.
        String sql = "SELECT a.id, a.user_id, v.brand, v.year, a.date " +
                     "FROM appointments a " +
                     "JOIN vehicles v ON a.vehicle_id = v.id " +
                     "ORDER BY a.date ASC";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM HH:mm");

            while (rs.next()) {
                int idCita = rs.getInt("id"); // Obtenemos el ID
                int idDueñoCita = rs.getInt("user_id");
                String marca = rs.getString("brand");
                String anio = rs.getString("year");
                java.sql.Timestamp fecha = rs.getTimestamp("date");

                String texto = marca + " " + anio + " - " + sdf.format(fecha);

                // Guardamos el ID en la cola
                colaDeCitas.add(new CitaInfo(idDueñoCita, idCita, texto));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando cola: " + e.getMessage());
        }
    }

    private void generarFilasDesdeCola() {
        
        panelTurnos.setLayout(new BoxLayout(panelTurnos, BoxLayout.Y_AXIS));
        panelTurnos.removeAll(); 

        while (!colaDeCitas.isEmpty()) {
            
            Modificar.CitaInfo cita = colaDeCitas.poll(); 

            javax.swing.JPanel panelFila = new javax.swing.JPanel();

            panelFila.setMaximumSize(new java.awt.Dimension(32767, 50));
            panelFila.setMinimumSize(new java.awt.Dimension(337, 50));
            panelFila.setPreferredSize(new java.awt.Dimension(337, 50));

            // --- Etiqueta con Texto ---
            javax.swing.JLabel lblNombre = new javax.swing.JLabel();
            lblNombre.setFont(new java.awt.Font("Arial", 1, 14));
            lblNombre.setForeground(new java.awt.Color(242, 242, 242));
            lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.LEFT); // Alineado a la izquierda para dejar espacio al botón
            lblNombre.setText(" " + cita.textoMostrar); 

            // --- 3. CREAMOS EL BOTÓN DEL OJO ---
            javax.swing.JButton btnVer = new javax.swing.JButton();
            
            // Configuramos la imagen (Redimensionada para que quepa bien)
            ImageIcon iconoOriginal = new ImageIcon(imgOjo);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(30, 20, Image.SCALE_SMOOTH);
            btnVer.setIcon(new ImageIcon(imagenEscalada));
            
            // Estilo del botón (opcional: quitar bordes para que se vea limpio)
            btnVer.setContentAreaFilled(false);
            btnVer.setBorderPainted(false);
            btnVer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            // --- ACCIÓN DEL BOTÓN ---
            btnVer.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    ContextoServicio contexto = new ContextoServicio(cita.idCita);
                    contexto.setVisible(true);
                    dispose();
                }
            });

            // --- LAYOUT ACTUALIZADO (Texto a la izquierda, Botón a la derecha) ---
            javax.swing.GroupLayout panelFilaLayout = new javax.swing.GroupLayout(panelFila);
            panelFila.setLayout(panelFilaLayout);
            
            panelFilaLayout.setHorizontalGroup(
                panelFilaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelFilaLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE) // Texto ocupa el espacio disponible
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(btnVer, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE) // Botón tamaño fijo
                    .addContainerGap())
            );
            
            panelFilaLayout.setVerticalGroup(
                panelFilaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelFilaLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(panelFilaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER) // Alineados al centro verticalmente
                        .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVer, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap())
            );

            panelTurnos.add(panelFila);
            panelTurnos.add(javax.swing.Box.createRigidArea(new java.awt.Dimension(0, 5)));
        }

        panelTurnos.revalidate();
        panelTurnos.repaint();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        panelTurnos = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(800, 600));
        setMinimumSize(new java.awt.Dimension(800, 600));

        jPanel1.setBackground(new java.awt.Color(133, 54, 54));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(133, 54, 54));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Turno Siguiente");
        jLabel3.setToolTipText("");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 0, 460, 70));

        javax.swing.GroupLayout panelTurnosLayout = new javax.swing.GroupLayout(panelTurnos);
        panelTurnos.setLayout(panelTurnosLayout);
        panelTurnosLayout.setHorizontalGroup(
            panelTurnosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 460, Short.MAX_VALUE)
        );
        panelTurnosLayout.setVerticalGroup(
            panelTurnosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 390, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addComponent(panelTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(panelTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(Modificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Modificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Modificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Modificar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Modificar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel panelTurnos;
    // End of variables declaration//GEN-END:variables
}
