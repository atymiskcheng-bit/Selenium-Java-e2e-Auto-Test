package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static Properties getProperties() {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");//finds the config prop file
            properties = new Properties();
            properties.load(file);//loads it
        } catch (Exception e) {
            e.printStackTrace();
        }
        return properties;
    }
}
