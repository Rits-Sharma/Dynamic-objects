import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties properties = new Properties();
        File propertiesFile = new File("data.properties");
        try {
            properties.load(new FileInputStream(propertiesFile));
        } catch (FileNotFoundException e) {
            System.out.println("File Not found");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("IOException Occurred!");
            e.printStackTrace();
        }
        String carBrand = properties.getProperty("CLASSNAME");
    
        try {
            Class<?> clazz = Class.forName(carBrand);
            Car raceCar = (Car) clazz.getDeclaredConstructors()[0].newInstance();
            Race myRace = new Race(raceCar);
            myRace.startRace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
