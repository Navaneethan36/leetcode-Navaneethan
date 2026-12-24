// Last updated: 12/24/2026, 2:50:36 PM
1class Solution {
2    public boolean isToeplitzMatrix(int[][] matrix) {
3        for(int i=1;i<matrix.length;i++){
4            for(int j=1;j<matrix[i].length;j++){
5
6            if(matrix[i][j] != matrix[i-1][j-1]){
7                return false;
8               }
9            }
10        }
11        return true;
12    }
13}