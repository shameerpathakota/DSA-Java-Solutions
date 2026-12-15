class Solution {
    List<int[]> result;
    int m;
    int n;
    int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    public int[][] findFarmland(int[][] land) {
        result = new ArrayList<>();

        m = land.length;
        n = land[0].length;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    int r1 = i;
                    int c1 = j;

                    int[] r2 = {-1};
                    int[] c2 = {-1};

                    dfs(land, i, j, r2, c2);
                    result.add(new int[]{r1, c1, r2[0], c2[0]});
                }
            }
        }

        int[][] ans = new int[result.size()][];
        for(int i = 0; i < result.size(); i++){
            ans[i] = result.get(i);
        }

        return ans;
    }

    void dfs(int[][] land, int i, int j, int[] r2, int[] c2){

        land[i][j] = 0;

        r2[0] = Math.max(r2[0], i);
        c2[0] = Math.max(c2[0], j);

        for(int[] dir : directions){
            int new_i = i + dir[0];
            int new_j = j + dir[1];

            if(new_i >= 0 && new_i < m && new_j >= 0 && new_j < n && land[new_i][new_j] == 1){
                dfs(land, new_i, new_j, r2, c2);
            }
        }
    }
}