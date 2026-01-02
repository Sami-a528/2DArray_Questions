public class SumOfDiago2 {
    public static void PrintSpiralMatrix(int matrix[][]) {
        int startRow = 0;
        int starCol  = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;
        while (startRow<=endRow && starCol<=endCol) {
            // TOP
            for(int j=starCol;j<=endCol;j++){
                System.out.print(matrix[startRow][j]+" ");
            }
            // RIGHT
            for(int i=startRow+1;i<=endRow;i++){
                System.out.print(matrix[i][endCol]+" ");
            }
            // BOTTOM
            for(int j=endCol-1;j>=starCol;j--){
                if(startRow==endRow){
                    break;
                }
                System.out.print(matrix[endRow][j]+" ");
            }
            // LEFT
            for(int i=endRow-1;i>=startRow+1;i--){
                if(starCol==endCol){
                    break;
                }
                System.out.print(matrix[i][starCol]+" ");
            }
            starCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();
    }
    public static int daigonalSum(int matrix[][]) {
        int sum = 0;
        for(int i=0;i<matrix.length;i++){
            //PD
            sum += matrix[i][i];
            //SD
            if(i != matrix.length-1-i)
                sum += matrix[i][matrix.length-1-i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                          {13, 14, 15, 16}
                        };
            //PrintSpiralMatrix(matrix);
            System.out.println(daigonalSum(matrix));
    }
}
// TIME COMPLEXITY = O(n).