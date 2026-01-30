package br.com.luana.qa.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {
    private static final Properties props = new Properties();

    static {
        try (InputStream is = ConfigManager.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (is != null) props.load(is);
            else throw new RuntimeException("config.properties não encontrado em resources/");
        } catch (IOException e) {
            throw new RuntimeException("Erro lendo config.properties", e);
        }
    }

    private ConfigManager() {}

    public static String get(String key) {
        return System.getProperty(key, props.getProperty(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
