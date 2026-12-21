class Solution {
    public int[][] generateMatrix(int n) {

        int[][] arr = new int[n][n];

        int m = arr.length;
        int num = 1;

        int firstrow = 0, lastrow = m-1;
        int firstcol = 0, lastcol = n-1;

        while(firstrow <= lastrow && firstcol <= lastcol){

            // left to right
            for(int i = firstcol; i <= lastcol; i++){
                arr[firstrow][i] = num;
                num++;
            }
            firstrow++;

            // top to bottom
            for(int i = firstrow; i <= lastrow; i++){
                arr[i][lastcol] = num;
                num++;
            }
            lastcol--;

            // right to left
            if(firstrow <= lastrow){
                for(int i = lastcol; i >= firstcol; i--){
                    arr[lastrow][i] = num;
                    num++;
                }
                lastrow--;
            }

            // bottom to top
            if(firstcol <= lastcol){
                for(int i = lastrow; i >= firstrow; i--){
                    arr[i][firstcol] = num;
                    num++;
                }
                firstcol++;
            }
        }

        return arr;
    }
}