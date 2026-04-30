package algorithms.maze;

public class MazeExercise {
    static final int N = 4;

    static int[][] maze = {
            {1, 0, 1, 1},
            {1, 1, 1, 0},
            {0, 0, 1, 1},
            {1, 1, 0, 1}
    };

    static int[][] path = new int[N][N];

    public static void main(String[] args) {
        if (solveMaze(0, 0)) {
            printPath();
        } else {
            System.out.println("Ingen løsning fundet.");
        }
    }

    // TODO: Implementer denne metode
    static boolean solveMaze(int row, int col) {
        // ...
        // 1. tjek grænser
        if (row < 0 || row >= N || col < 0 || col >= N || maze[row][col] == 0 || path[row][col] == 1) {
            return false;
        }
        // 2. Tjek om der er væg
        if (maze[row][col] == 0) {
            return false;
        }
        // Tjek om allere er besøgt
        if (path[row][col] != 0) {
            return false;
        }
        // 3. Markér som besøgt
        path[row][col] = 1;

        // 4. Tjek om mål er nået
        if (row == N - 1 && col == N - 1) {
            return true;
        }

        // 6. Prøv alle 4 retninger
        // Ned
        if (solveMaze(row + 1, col)) {
            return true;
        }
        // Højre
        if (solveMaze(row, col + 1)) {
            return true;
        }
        // Op
        if (solveMaze(row - 1, col)) {
            return true;
        }
        // Venstre
        if (solveMaze(row, col - 1)) {
            return true;
        }
        // 7. Backtrack (ingen løsning fundet på denne sti)
        path[row][col] = 0;
        return false;
    }
    /*
    Tjek grænser → hvis udenfor array, stop
    Tjek væg → hvis maze[row][col] == 0, det kan ikke gå her
    Tjek besøgt → hvis path[row][col] == 1, vi var her før
    Markér stien → path[row][col] = 1 (vi er her nu)
    Mål tjek → hvis vi er ved (3,3), vi vandt!
    Prøv 4 retninger → hvis nogen virker, return true
    Backtrack → ingen virkede, så undo: path[row][col] = 0 og return false
     */


    static void printPath() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(path[i][j] + " ");
            }
            System.out.println();
        }
    }
}