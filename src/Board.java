package src;

public class Board {

    private char[][] b = new char[3][3];

    public Board() {
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                b[r][c] = ' ';
    }

    public char[][] get() {
        return b;
    }

    public boolean makeMove(int r, int c, char p) {
        if (r < 0 || r > 2 || c < 0 || c > 2)
            return false;
        if (b[r][c] != ' ')
            return false;
        b[r][c] = p;
        return true;
    }

    public boolean isFull() {
        for (char[] row : b)
            for (char cell : row)
                if (cell == ' ')
                    return false;
        return true;
    }

    public boolean hasWon(char p) {
        // rows + cols
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p)
                return true;
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p)
                return true;
        }

        // diagonals
        if (b[0][0] == p && b[1][1] == p && b[2][2] == p)
            return true;
        if (b[0][2] == p && b[1][1] == p && b[2][0] == p)
            return true;

        return false;
    }

    public void print() {
        System.out.println("\n  0   1   2");
        System.out.println("-------------");
        for (int r = 0; r < 3; r++) {
            System.out.print(r + "| ");
            for (int c = 0; c < 3; c++) {
                System.out.print(b[r][c] + " | ");
            }
            System.out.println("\n-------------");
        }
    }
}
