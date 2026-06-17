import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> staff = new ArrayList<>();

        staff.add(new FullTime("John", 5000));
        staff.add(new Contractor("Alice", 40, 20));

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("payroll_report.txt"))) {

            for (Employee e : staff) {
                bw.write(e.name + " - Pay: " + e.calculatePay());
                bw.newLine();
            }

            System.out.println("Payroll report generated.");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}