package dsaproject;

public class Board {
    public char[][] grid = new char[6][7];

    public Board() {
        for (int i = 0; i < 6; i++)
            for (int j = 0; j < 7; j++)
                grid[i][j] = ' ';
    }

    public boolean dropDisc(int col, char player) {
        for (int row = 5; row >= 0; row--) {
            if (grid[row][col] == ' ') {
                grid[row][col] = player;
                return true;
            }
        }
        return false;
    }

    public boolean isWin(char player) {
        for (int r = 0; r < 6; r++)
            for (int c = 0; c < 7; c++) {
                if (c + 3 < 7 &&
                    grid[r][c] == player &&
                    grid[r][c+1] == player &&
                    grid[r][c+2] == player &&
                    grid[r][c+3] == player) return true;

                if (r + 3 < 6 &&
                    grid[r][c] == player &&
                    grid[r+1][c] == player &&
                    grid[r+2][c] == player &&
                    grid[r+3][c] == player) return true;

                if (r + 3 < 6 && c + 3 < 7 &&
                    grid[r][c] == player &&
                    grid[r+1][c+1] == player &&
                    grid[r+2][c+2] == player &&
                    grid[r+3][c+3] == player) return true;

                if (r - 3 >= 0 && c + 3 < 7 &&
                    grid[r][c] == player &&
                    grid[r-1][c+1] == player &&
                    grid[r-2][c+2] == player &&
                    grid[r-3][c+3] == player) return true;
            }
        return false;
    }

    public boolean isFull() {
        for (int c = 0; c < 7; c++)
            if (grid[0][c] == ' ') return false;
        return true;
    }

    public void printBoard() {
        for (char[] row : grid) {
            for (char cell : row)
                System.out.print("|" + (cell == ' ' ? ' ' : cell));
            System.out.println("|");
        }
        System.out.println(" 0 1 2 3 4 5 6 ");
    }

    public Board copy() {
        Board b = new Board();
        for (int i = 0; i < 6; i++)
            System.arraycopy(this.grid[i], 0, b.grid[i], 0, 7);
        return b;
    }

    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid)
            for (char cell : row)
                sb.append(cell);
        return sb.toString();
    }

    public char[][] getGrid() {
        return grid;
    }
}

