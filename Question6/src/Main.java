import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> guests = new ArrayList<>();

        guests.add("John");
        guests.add("Alice");
        guests.add("John");
        guests.add("Bob");
        guests.add("Alice");

        System.out.println("Duplicate names:");

        for (int i = 0; i < guests.size(); i++) {
            for (int j = i + 1; j < guests.size(); j++) {
                if (guests.get(i).equals(guests.get(j))) {
                    System.out.println(guests.get(i));
                    break;
                }
            }
        }
    }
}