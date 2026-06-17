import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        double[] sales = {1200.50, 1350.75, 980.25, 1450.00, 1100.50, 1600.75, 1250.25};

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("weekly_sales.txt"))) {

            for (double s : sales) {
                bw.write(String.valueOf(s));
                bw.newLine();
            }

            System.out.println("Sales data saved successfully.");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}