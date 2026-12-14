class Solution {
    public int countPyramids(int[][] grid) {
        int result = countInversePyramids(grid);

        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for(int i = 0; i < rows; i++){
            reversed[i] = grid[rows-1-i];
        }

        result += countInversePyramids(reversed);

        return result;

    }

    static int countInversePyramids(int[][] original){
        int rows = original.length;
        int cols = original[0].length;
        int count = 0;

        int[][] grid = new int[rows][];
        for(int i = 0; i < rows; i++){
            grid[i] = original[i].clone();
        }

        for(int i = 1; i < rows; i++){
            for(int j = 1; j < cols-1; j++){
                if(grid[i][j] == 1 && grid[i-1][j] > 0){
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                    count += (grid[i][j] - 1);
                }
            }
        }

        return count;
    }
}