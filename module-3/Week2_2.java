
/*
 * Name: Christopher Burns
 * Date: December 15, 2026
 * Assignment 3.2
 * Purpose: Use nested for loops to display a numerical
 * pyramid with an aligned @ symbol at the end of each row.
 */

public class Week2_2 {

    public static void main(String[] args) {

        final int ROWS = 7;

        // Outer loop controls the number of rows.
        for (int row = 0; row < ROWS; row++) {

            StringBuilder line = new StringBuilder();

            // Add leading spaces to center the pyramid.
            for (int space = 0; space < ROWS - row - 1; space++) {
                line.append("  ");
            }

            // Display ascending powers of two.
            for (int column = 0; column <= row; column++) {
                line.append((int) Math.pow(2, column)).append(" ");
            }

            // Display descending powers of two.
            for (int column = row - 1; column >= 0; column--) {
                line.append((int) Math.pow(2, column)).append(" ");
            }

            // Add trailing spaces and align the @ symbol.
            System.out.printf("%-32s@%n", line);
        }
    }
}
