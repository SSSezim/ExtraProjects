import java.util.Scanner;

public class MazeExplorer {

    static int[][] maze = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1, 0, 1},
            {1, 0, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 2, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };


    static int playerRow = 1;
    static int playerCol = 1;
    static int moves = 0;


    static void printMaze() {
        System.out.println("Legend: # wall, . path, E exit, P player");
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                char ch;
                if (r == playerRow && c == playerCol) {
                    ch = 'P';
                } else if (maze[r][c] == 1) {
                    ch = '#';
                } else if (maze[r][c] == 2) {
                    ch = 'E';
                } else {
                    ch = '.';
                }
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }


    static boolean insideMaze(int r, int c) {
        return r >= 0 && r < maze.length && c >= 0 && c < maze[r].length;
    }


    static boolean tryMove(int rowStep, int colStep) {
        int newRow = playerRow + rowStep;
        int newCol = playerCol + colStep;

        if (!insideMaze(newRow, newCol)) {
            System.out.println("Cannot move: outside the maze.");
            return false;
        }
        if (maze[newRow][newCol] == 1) {
            System.out.println("Cannot move: there is a wall.");
            return false;
        }

        playerRow = newRow;
        playerCol = newCol;
        moves++;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean finished = false;

        System.out.println("=== Maze Explorer ===");
        System.out.println("Commands: up, down, left, right, exit");

        while (!finished) {
            System.out.println();
            printMaze();
            System.out.print("Move: ");
            String command = sc.nextLine().trim().toLowerCase();

            if (command.equals("exit")) {
                System.out.println("You quit the game. Successful moves: " + moves);
                finished = true;
            } else if (command.equals("up") || command.equals("down")
                    || command.equals("left") || command.equals("right")) {
                int rowStep = 0;
                int colStep = 0;
                if (command.equals("up")) {
                    rowStep = -1;
                } else if (command.equals("down")) {
                    rowStep = 1;
                } else if (command.equals("left")) {
                    colStep = -1;
                } else {
                    colStep = 1;
                }

                if (tryMove(rowStep, colStep)) {
                    System.out.println("Player moves one cell " + command + ".");
                    if (maze[playerRow][playerCol] == 2) {
                        System.out.println();
                        printMaze();
                        System.out.println("Congratulations! You reached the exit!");
                        System.out.println("Successful moves: " + moves);
                        finished = true;
                    }
                }
            } else {
                System.out.println("Invalid command. Use: up, down, left, right, exit.");
            }
        }
        sc.close();
    }
}