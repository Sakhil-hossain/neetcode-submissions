
class Solution {

    public Node construct(int[][] grid) {
        return solve(grid, 0, 0, grid.length);
    }

    private Node solve(int[][] grid, int row, int col, int size) {

        // Check whether the current region is uniform
        boolean same = true;
        int value = grid[row][col];

        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {

                if (grid[i][j] != value) {
                    same = false;
                    break;
                }
            }
            if (!same) break;
        }

        // If all values are the same, create a leaf
        if (same) {
            return new Node(value == 1, true);
        }

        // Divide the region into four parts
        int half = size / 2;

        Node topLeft = solve(grid, row, col, half);

        Node topRight = solve(grid, row, col + half, half);

        Node bottomLeft = solve(grid, row + half, col, half);

        Node bottomRight = solve(grid, row + half,
                                 col + half, half);

        // Create an internal node
        return new Node(
            true,
            false,
            topLeft,
            topRight,
            bottomLeft,
            bottomRight
        );
    }
}
