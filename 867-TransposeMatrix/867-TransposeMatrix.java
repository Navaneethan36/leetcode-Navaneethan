// Last updated: 12/24/2026, 9:27:50 AM
1class Solution {
2    public int[][] transpose(int[][] matrix) {
3        int r = matrix.length;
4        int c = matrix[0].length;
5
6        int[][] result = new int[c][r];
7
8        for(int i=0;i<r;i++){
9            for(int j=0;j<c;j++){
10
11                result[j][i] = matrix[i][j];
12            }
13        }
14        return result;
15    }
16}