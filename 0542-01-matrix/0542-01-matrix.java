class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] distance = new int[m][n];
        for(int i = 0; i < m; i++) {
            Arrays.fill(distance[i], -1);
        }
        Queue<int[]> queue = new LinkedList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 0) {
                    distance[i][j] = 0;
                    queue.offer(new int[]{i, j}); 
                }
            }
        }
        while(!queue.isEmpty()) {
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];
            if(r - 1 >= 0 && distance[r - 1][c] == -1) {
                distance[r - 1][c] = distance[r][c] + 1;
                queue.offer(new int[]{r - 1, c});
            }
            if(r + 1 < m && distance[r + 1][c] == -1) {
                distance[r + 1][c] = distance[r][c] + 1;
                queue.offer(new int[]{r + 1, c});
            }
            if(c - 1 >= 0 && distance[r][c - 1] == -1) {
                distance[r][c - 1] = distance[r][c] + 1;
                queue.offer(new int[]{r, c - 1});
            }
            if(c + 1 < n  && distance[r][c + 1] == -1) {
                distance[r][c + 1] = distance[r][c] + 1;
                queue.offer(new int[]{r, c + 1});
            }
        }
        return distance;
    }
}