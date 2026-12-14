package database;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
public class AppConfig {
    private static final String FILE_NAME = "config.properties";
    private static final Properties props = new Properties();

    static {
        reload();
    }
    public static void reload() {
        props.clear();
        try (FileInputStream in = new FileInputStream(FILE_NAME)) {
            props.load(in);
        } catch (IOException ex) {
         
        }
    }

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        return Boolean.parseBoolean(props.getProperty(key, String.valueOf(defaultValue)));
    }

    public static void set(String key, String value) {
        props.setProperty(key, value == null ? "" : value);
    }
    public static void save() throws IOException {
        try (FileOutputStream out = new FileOutputStream(FILE_NAME)) {
            props.store(out, "Student Management System settings");
        }
    }
}
