import java.util.Scanner;


public class Board {
    Scanner userInput = new Scanner(System.in);
    Pawn[][] fields;


    public Coordinates getCoordinates(){
        System.out.println("Enter letter ");
        char input = userInput.next().charAt(0);
        int x = Character.toUpperCase(input) - 'A';

        System.out.println("Enter number:");
        int y = userInput.nextInt() - 1;

        return new Coordinates(x,y);

    }


    public void displayBoard() {
        int n;

        do {
            System.out.println("Enter a number between 10 and 20:");

            while (!userInput.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer:");
                userInput.next();
            }

            n = userInput.nextInt();

            if (n < 10 || n > 20) {
                System.out.println("Number out of range. Try again!");
            }

        } while (n < 10 || n > 20);

        fields = new Pawn[n][n];
        initializePawns();
        System.out.print(this);



    }

    public void initializePawns() {
        int n = fields.length;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {

                if ((row + col) % 2 == 1) {

                    if (row < 4) {
                        fields[row][col] = new Pawn(Color.BLACK, new Coordinates(col, row));
                    }

                    if (row >= n - 4) {
                        fields[row][col] = new Pawn(Color.WHITE, new Coordinates(col, row));
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        int n = fields.length;

        result.append("   ");

        for (int col = 0; col < n; col++) {
            result.append((char) ('A' + col)).append(" ");
        }

        result.append("\n");

        for (int i = 0; i < n; i++) {

            result.append(String.format("%2d ", i + 1));

            for (int j = 0; j < n; j++) {

                if (fields[i][j] == null) {
                    result.append(". ");
                } else {
                    result.append(fields[i][j]).append(" ");
                }

            }

            result.append("\n");
        }

        return result.toString();
    }

}