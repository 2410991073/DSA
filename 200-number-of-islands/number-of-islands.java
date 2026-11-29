class Solution {
    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] vis = new boolean[m][n];

        int count = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == '1' && !vis[i][j]) {

                    bfs(i, j, grid, vis);
                    count++;
                }
            }
        }
        return count;
    }

    class Pair {
        int row, col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    private void bfs(int i, int j, char[][] grid, boolean[][] vis) {

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(i, j));
        vis[i][j] = true;

        while(!q.isEmpty()) {

            Pair front = q.remove();

            int row = front.row;
            int col = front.col;

            // Up
            if(row > 0 && !vis[row-1][col] && grid[row-1][col] == '1') {
                q.add(new Pair(row-1, col));
                vis[row-1][col] = true;
            }

            // Down
            if(row+1 < grid.length && !vis[row+1][col] && grid[row+1][col] == '1') {
                q.add(new Pair(row+1, col));
                vis[row+1][col] = true;
            }

            // Left
            if(col > 0 && !vis[row][col-1] && grid[row][col-1] == '1') {
                q.add(new Pair(row, col-1));
                vis[row][col-1] = true;
            }

            // Right
            if(col+1 < grid[0].length && !vis[row][col+1] && grid[row][col+1] == '1') {
                q.add(new Pair(row, col+1));
                vis[row][col+1] = true;
            }
        }
    }
}