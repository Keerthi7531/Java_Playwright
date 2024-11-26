package playwrightFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties properties;

    public Properties configReader() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\User\\IdeaProjects\\Java with Playwright\\src\\test\\java\\data\\config.properties");
            properties.load(fis);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return properties;
    }

}
