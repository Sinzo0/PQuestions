import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {

    static void readConfig() throws FileNotFoundException {
        File file = new File("config.txt");
        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }

        sc.close();
    }

    static void createDefaultConfig() {
        try {
            FileWriter fw = new FileWriter("config.txt");
            fw.write("username=admin\n");
            fw.write("theme=light\n");
            fw.write("language=en\n");
            fw.close();

            System.out.println("Default config file created.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        try {
            readConfig();
        } catch (FileNotFoundException e) {
            System.out.println("Config file not found.");
            createDefaultConfig();
        }
    }
}