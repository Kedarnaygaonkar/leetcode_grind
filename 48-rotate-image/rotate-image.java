class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int matrix2[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix2[i][j]=matrix[i][j];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=matrix2[n-1-j][i];

                // 1st
                // arr[0][0]=arr[3][0];
                // arr[0][1]=arr[2][0];
                // arr[0][2]=arr[1][0];
                // arr[0][3]=arr[0][0];

                // arr[1][0]=arr[3][1]
                // arr[1][1]=arr[2][1]
                // arr[1][2]=arr[1][1]
                // arr[1][3]=arr[0][1]

                // arr[2][0]=arr[3][2]
                // arr[2][1]=arr[2][2]
                // arr[2][2]=arr[1][2]
                // arr[2][3]=arr[0][2]

                // arr[3][0]=arr[3][3]
                // arr[3][1]=arr[2][3]
                // arr[3][2]=arr[1][3]
                // arr[3][3]=arr[0][3]
            }
        }
    }
}