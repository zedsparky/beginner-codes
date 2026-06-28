public class heartpattern {
    public static void main(String[] args) {

        // Upper part of heart
        for (int i = 0; i < 2; i++) {

            // Left stars
            for (int j = 0; j < 2 - i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * i + 3; j++) {
                System.out.print("*");
            }

            // Middle spaces
            for (int j = 0; j < 4 - 2 * i; j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 0; j < 2 * i + 3; j++) {
                System.out.print(" ❤️");
            }

            System.out.println();
        }

        // Lower part (inverted pyramid)
        for (int i = 0; i < 5; i++) {

            // Leading spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 0; j < 11 - 2 * i; j++) {
                System.out.print("❤️");
            }

            System.out.println();
        }
    }
}
