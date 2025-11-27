package com.mycompany.mcqueenmechanic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
    
    // 1. EL HOSTNAME: Lo sacamos de tu imagen, pero agregamos el dominio de render.
    // En tu imagen el Hostname interno empieza con "dpg-...", úsalo completo.
    // NOTA: Asegúrate de que este sea el HOSTNAME EXTERNO. 
    // Normalmente es: dpg-[tu_id]-a.oregon-postgres.render.com
    private static final String HOST = "dpg-d4ih674hg0os739u44e0-a.oregon-postgres.render.com";
    
    // 2. LA BASE DE DATOS: En tu imagen dice "mqueendb"
    private static final String DB_NAME = "mqueendb";
    
    // 3. ARMAMOS LA URL COMPLETA JDBC
    // Estructura: jdbc:postgresql://[HOST]:[PUERTO]/[BASE_DE_DATOS]?sslmode=require
    // Agregamos &stringtype=unspecified al final
    private static final String URL = "jdbc:postgresql://" + HOST + ":5432/" + DB_NAME + "?sslmode=require&stringtype=unspecified";

    private static final String USER = "root"; 
    private static final String PASS = "HKiUUn47RiYJcBEotLjUE0GveHaNa4rL"; 

    public static Connection getConexion() {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            
            // Imprimimos la URL para verificar en consola si hay errores
            System.out.println("Intentando conectar a: " + URL);

            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("¡Conexión exitosa a PostgreSQL en Render!");
            
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: No se encontró el driver de PostgreSQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar a la BD: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
}