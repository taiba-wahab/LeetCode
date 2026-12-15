class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        ArrayList<int[]> result = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                int[] temp = new int[4];
                boolean isFarm = false;
                if(land[i][j] == 1) {
                    isFarm = true;
                    temp[0] = i; 
                    temp[1] = j;
                    int col = j;
                    while(col < n && land[i][col] == 1) col++;
                    int row = i;
                    while(row < m && land[row][j] == 1) row++;
                    temp[2] = row - 1;
                    temp[3] = col - 1;
                    for(int r = i; r < row; r++) {
                        for(int c = j; c < col; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
                if(isFarm) result.add(temp);
            }
        }
        int len = result.size();
        int[][] ans = new int[len][4];
        for(int i = 0; i < len; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
}