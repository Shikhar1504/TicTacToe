package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AIPlayer {

    private char ai = 'O';
    private char human = 'X';
    private Random rand = new Random();

    private int difficulty = 3; // default Hard

    public AIPlayer() {
    }

    public void setDifficulty(int level) {
        this.difficulty = level;
    }

    // -------------------------
    // PUBLIC: choose best move
    // -------------------------
    public int[] getBestMove(Board board) {

        switch (difficulty) {

            case 1: // EASY
                return randomMove(board);

            case 2: // MEDIUM
                int[] clever = smartMove(board);
                if (clever != null)
                    return clever;
                return randomMove(board);

            case 3: // HARD (minimax)
            default:
                return minimaxMove(board);
        }
    }

    // -------------------------
    // EASY MODE → RANDOM MOVE
    // -------------------------
    private int[] randomMove(Board board) {
        List<int[]> moves = new ArrayList<>();
        char[][] b = board.get();

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (b[r][c] == ' ')
                    moves.add(new int[] { r, c });

        return moves.get(rand.nextInt(moves.size()));
    }

    // -------------------------
    // MEDIUM MODE → WIN OR BLOCK
    // -------------------------
    private int[] smartMove(Board board) {
        char[][] b = board.get();

        // 1. AI CAN WIN → take winning move
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (b[r][c] == ' ') {
                    b[r][c] = ai;
                    if (board.hasWon(ai)) {
                        b[r][c] = ' ';
                        return new int[] { r, c };
                    }
                    b[r][c] = ' ';
                }

        // 2. AI BLOCK PLAYER
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (b[r][c] == ' ') {
                    b[r][c] = human;
                    if (board.hasWon(human)) {
                        b[r][c] = ' ';
                        return new int[] { r, c };
                    }
                    b[r][c] = ' ';
                }

        return null;
    }

    // -------------------------
    // HARD MODE → MINIMAX
    // -------------------------
    private int[] minimaxMove(Board board) {
        int best = Integer.MIN_VALUE;
        int[] move = { -1, -1 };

        char[][] b = board.get();

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (b[r][c] == ' ') {
                    b[r][c] = ai;
                    int score = minimax(board, false);
                    b[r][c] = ' ';

                    if (score > best) {
                        best = score;
                        move[0] = r;
                        move[1] = c;
                    }
                }

        return move;
    }

    private int minimax(Board board, boolean maximize) {
        char[][] b = board.get();

        if (board.hasWon(ai))
            return 10;
        if (board.hasWon(human))
            return -10;
        if (board.isFull())
            return 0;

        int best = maximize ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (b[r][c] == ' ') {

                    b[r][c] = maximize ? ai : human;
                    int val = minimax(board, !maximize);
                    b[r][c] = ' ';

                    best = maximize ? Math.max(best, val)
                            : Math.min(best, val);
                }

        return best;
    }
}
