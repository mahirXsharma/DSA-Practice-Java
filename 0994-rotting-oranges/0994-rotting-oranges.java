class Solution {
    public int orangesRotting(int[][] grid) {
        
        int dirs[][] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        // n -> 10 m->10
        int n = grid.length, m = grid[0].length, fo = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 2) q.add(new int[]{i, j});
                if(grid[i][j] == 1) fo++;
            }
        }
        if(fo == 0) return 0;
        int ans  = 0;
        while(!q.isEmpty()){
            int size = q.size();
            if(fo == 0) break;
            for(int i=0; i<size; i++){
                int curr[] = q.poll();
                for(int dir[] : dirs){
                    int nextR = curr[0] + dir[0];
                    int nextC = curr[1] + dir[1];

                    if(nextR<n && nextC < m && nextR >=0 && nextC >=0){
                        int tar = grid[nextR][nextC];
                        if(tar == 1){
                            fo--;
                            grid[nextR][nextC] = 2;
                            q.add(new int[] {nextR, nextC});
                        }
                    }
                }
            }
            ans++;
        }

        return fo == 0 ? ans : -1;
    }
}