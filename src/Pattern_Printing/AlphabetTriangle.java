package Pattern_Printing;

public class AlphabetTriangle {
        public static void main(String[] args) {
            char ch = 'A';
            int rows = 4; // Total number of rows (A to D)

            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(ch + " ");
                }
                System.out.println();
                ch++; // Move to the next character ('B', 'C', 'D')
            }
        }
    }

