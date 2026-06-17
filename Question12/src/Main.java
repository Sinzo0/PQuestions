public class Main {
    public static void main(String[] args) {

        int[] responses = {
                5, 4, 3, 5, 2, 1, 4, 5, 3, 2,
                1, 5, 4, 3, 2, 1, 5, 4, 3, 2,
                1, 5, 4, 3, 2, 1, 5, 4, 3, 2,
                1, 5, 4, 3, 2, 1, 5, 4, 3, 2,
                1, 5, 4, 3, 2, 1, 5, 4, 3, 2
        };

        int[] freq = new int[6];

        for (int r : responses) {
            freq[r]++;
        }

        System.out.println("Rating Frequencies:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Rating " + i + ": " + freq[i]);
        }
    }
}