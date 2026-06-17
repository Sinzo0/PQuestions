import java.util.ArrayList;
import java.util.Scanner;

class ExamScores {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<>();

        System.out.print("How many scores do you want to enter? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter score " + (i + 1) + ": ");
            int score = sc.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("Invalid score! Please enter a value between 0 and 100.");
                i--; // repeat the same iteration
            } else {
                scores.add(score);
            }
        }

        System.out.println("\nResults:");
        for (int i = 0; i < scores.size(); i++) {
            int score = scores.get(i);

            if (score >= 90) {
                System.out.println(score + " - Distinction");
            } else if (score >= 40) {
                System.out.println(score + " - Pass");
            } else {
                System.out.println(score + " - Fail");
            }
        }

        sc.close();
    }
}