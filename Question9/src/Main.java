import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        try {
            File file = new File("server.log");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                if (line.contains("ERROR")) {
                    list.add(line);
                }
            }

            sc.close();

            System.out.println("Lines containing ERROR:");
            for (String s : list) {
                System.out.println(s);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}