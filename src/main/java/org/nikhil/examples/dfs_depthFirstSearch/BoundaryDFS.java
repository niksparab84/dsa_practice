package org.nikhil.examples.dfs_depthFirstSearch;

import java.util.HashSet;
import java.util.Set;

/**
 * find cells that are connected to the edge of a grid, i.e. all connected cells which are on boundary of the matrix. The naive way is to check every cell and
 * finding "can this cell reach the boundary?" But that's inefficient.
 * The trick is to flip the question: instead of checking if each cell can reach the border, start from the border and see which cells can be reached from this
 * boundary cell. Run DFS from each relevant cell on the boundary, and everything you visit is "connected to the edge."
 */
public class BoundaryDFS {


    public void findBoundaryConnected(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Set<String> visited = new HashSet<>();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // Start DFS from boundary cells with value 1
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == 1) dfs(grid, r, 0, visited, directions);
            if (grid[r][cols-1] == 1) dfs(grid, r, cols-1, visited, directions);
        }
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 1) dfs(grid, 0, c, visited, directions);
            if (grid[rows-1][c] == 1) dfs(grid, rows-1, c, visited, directions);
        }
    }
    void dfs(int[][] grid, int r, int c, Set<String> visited, int[][] directions) {
        String key = r + "," + c;
        if (visited.contains(key)) return;
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;
        if (grid[r][c] != 1) return;
        visited.add(key);
        for (int[] d : directions) dfs(grid, r + d[0], c + d[1], visited, directions);
    }
}
