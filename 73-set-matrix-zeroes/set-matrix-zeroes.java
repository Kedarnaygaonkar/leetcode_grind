class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int mat2[][]=new int[m][n];
        int arr[][]=new int[m*n][2];
        for(int i=0;i<arr.length;i++){
            arr[i][0]=-1;
            arr[i][1]=-1;
        }
        int l=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    arr[l][0]=i;
                    arr[l][1]=j;
                    l++;
                }
            }
        }
        for(int i=0;i<m*n;i++){
            if(arr[i][0]!=-1){
                for(int k=0;k<arr[i][1];k++){
                    matrix[arr[i][0]][k]=0;
                }
                for(int k=arr[i][1];k<n;k++){
                    matrix[arr[i][0]][k]=0;
                }
                for(int k=0;k<arr[i][0];k++){
                    matrix[k][arr[i][1]]=0;
                }
                for(int k=arr[i][0];k<m;k++){
                    matrix[k][arr[i][1]]=0;
                }
            }
        }
    }
}