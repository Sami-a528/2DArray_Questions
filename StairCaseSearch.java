public class StairCaseSearch {
    public static boolean PrintStaircaseSearch(int matrix[][],int key) {
        int row = 0;
        int col = matrix[0].length-1;
        while (row<matrix.length&&col>=0) {
            if(key == matrix[row][col]){
                System.out.println("Key is Found at ("+row+","+col+")");
                return true;
            }else if (key<matrix[row][col]) {
                col--;   // MOVE LEFT
            }else{
                row++;   // MOVE BOTTOM
            }
        }
        System.out.println("Key is not Found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50},  
        } ;
        int key = 39;
        PrintStaircaseSearch(matrix, key);
    }
}
// Search in sorted matrix by the staircase approach by the top right corner element