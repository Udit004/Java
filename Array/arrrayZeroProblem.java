package Array;

public class arrrayZeroProblem {

    static void makenegative(int[][] arr, int rowIndex, int colIndex) {
        int row = arr.length;
        int col = arr[0].length;
        for(int i=0; i<col; i++) {
            arr[rowIndex][i] = -1;
        }
        for(int j=0; j<row; j++) {
            arr[j][colIndex] = -1;
        }
    }

    static void zeroMatrix(int[][] arr){
        int row = arr.length;
        int col = arr[0].length;
        int rowIndex;
        int colIndex;
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(arr[i][j] == 0){
//                    rowIndex = i;
//                    colIndex = j;
                    makenegative(arr,i,j);
                }
            }
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(arr[i][j] == -1){
                    arr[i][j] = 0;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[][] arr = {{1,1,1},{1,0,1},{1,1,1}};
        zeroMatrix(arr);
        for (int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
