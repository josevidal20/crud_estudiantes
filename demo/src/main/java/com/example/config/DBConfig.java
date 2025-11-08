package com.example.config;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = DBConfig.class.getClassLoader().getResourceAsStream("database.properties")) {
            if (input == null) {
                System.err.println(" Error no se encontró el archivo ");
            } else {
                PROPERTIES.load(input);
            }
        } catch (IOException ex) {
            System.err.println(" Error al cargar el archivo de propiedades " + ex.getMessage());
        }
    }

    public static String getUrl() { return PROPERTIES.getProperty("db.url"); }
    public static String getUser() { return PROPERTIES.getProperty("db.usuario"); }
    public static String getPassword() { return PROPERTIES.getProperty("db.contraseña"); }
    public static String getDriver() { return PROPERTIES.getProperty("db.driver"); }
}