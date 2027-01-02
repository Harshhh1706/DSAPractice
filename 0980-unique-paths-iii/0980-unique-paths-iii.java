class Solution {

    public int uniquePathsIII(int[][] grid) {

        int startRow = 0;
        int startCol = 0;
        int count = 0;

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                }

                if (grid[i][j] != -1) {
                    count++;
                }
            }
        }

        return solve(grid, startRow, startCol, count);
    }

    private int solve(int[][] grid, int row,
                      int col, int count) {

        if (row < 0 || col < 0 ||
            row >= grid.length ||
            col >= grid[0].length ||
            grid[row][col] == -1) {

            return 0;
        }

        if (grid[row][col] == 2) {

            if (count == 1) {
                return 1;
            }

            return 0;
        }

        int temp = grid[row][col];

        grid[row][col] = -1;

        int down = solve(grid, row + 1, col, count - 1);

        int left = solve(grid, row, col - 1, count - 1);

        int right = solve(grid, row, col + 1, count - 1);

        int up = solve(grid, row - 1, col, count - 1);

        grid[row][col] = temp;

        return down + left + right + up;
    }
}