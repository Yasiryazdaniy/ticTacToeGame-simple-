import java.util.*;

public class Main {

    // 🎨 Colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";     // X
    static final String BLUE = "\u001B[34m";    // O
    static final String GREEN = "\u001B[32m";
    static final String CYAN = "\u001B[36m";
    static final String YELLOW = "\u001B[33m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char[][] array = new char[3][3];

        // Initialize board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                array[i][j] = ' ';
            }
        }

        System.out.println(CYAN + "\n🎮 TIC TAC TOE GAME 🎮\n" + RESET);

        int win = 0;

        for (int i = 1; i <= 9; i++) {
            if (win == 1) break;

            int x;
            if (i % 2 != 0) {
                System.out.print(RED + "X turn (1-9): " + RESET);
                x = sc.nextInt();
            } else {
                System.out.print(BLUE + "O turn (1-9): " + RESET);
                x = sc.nextInt();
            }

            int y = 0, z = 0;
            switch (x) {
                case 1 -> { y = 0; z = 0; }
                case 2 -> { y = 0; z = 1; }
                case 3 -> { y = 0; z = 2; }
                case 4 -> { y = 1; z = 0; }
                case 5 -> { y = 1; z = 1; }
                case 6 -> { y = 1; z = 2; }
                case 7 -> { y = 2; z = 0; }
                case 8 -> { y = 2; z = 1; }
                case 9 -> { y = 2; z = 2; }
                default -> {
                    System.out.println(YELLOW + "Invalid move!" + RESET);
                    i--;
                    continue;
                }
            }

            win = blocks(i, y, z, array);

            if (win == 1) {
                if (i % 2 == 0)
                    System.out.println(BLUE + "\n🎉 O PLAYER WON 🎉" + RESET);
                else
                    System.out.println(RED + "\n🎉 X PLAYER WON 🎉" + RESET);
            }
        }
    }

    static int blocks(int i, int y, int z, char[][] array) {

        if (array[y][z] != ' ') {
            System.out.println(YELLOW + "Position already taken!" + RESET);
            return 0;
        }

        array[y][z] = (i % 2 != 0) ? 'X' : 'O';

        // 🧱 Print Board
        System.out.println(CYAN + "\nCurrent Board:" + RESET);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (array[r][c] == 'X')
                    System.out.print(RED + " X " + RESET);
                else if (array[r][c] == 'O')
                    System.out.print(BLUE + " O " + RESET);
                else
                    System.out.print("   ");

                if (c < 2) System.out.print(GREEN + "|" + RESET);
            }
            System.out.println();
            if (r < 2) System.out.println(GREEN + "---+---+---" + RESET);
        }

        // ✅ Win check
        if ((array[0][0] != ' ' && array[0][0] == array[0][1] && array[0][1] == array[0][2]) ||
                (array[1][0] != ' ' && array[1][0] == array[1][1] && array[1][1] == array[1][2]) ||
                (array[2][0] != ' ' && array[2][0] == array[2][1] && array[2][1] == array[2][2]) ||
                (array[0][0] != ' ' && array[0][0] == array[1][0] && array[1][0] == array[2][0]) ||
                (array[0][1] != ' ' && array[0][1] == array[1][1] && array[1][1] == array[2][1]) ||
                (array[0][2] != ' ' && array[0][2] == array[1][2] && array[1][2] == array[2][2]) ||
                (array[0][0] != ' ' && array[0][0] == array[1][1] && array[1][1] == array[2][2]) ||
                (array[0][2] != ' ' && array[0][2] == array[1][1] && array[1][1] == array[2][0])) {
            return 1;
        }

        return 0;
    }
}
