public class StairCaseSearch2 {
    public static boolean PrintStaircaseSearch(int matrix[][],int key) {
        int row = matrix.length-1;
        int col = 0;
        while (row<=matrix.length-1 && col>=0) {
            if(key == matrix[row][col]){
                System.out.println("Key is Found at ("+row+","+col+")");
                return true;
            }else if (key<matrix[row][col]) {
                row--;   // MOVE TOP
            }else{
                col++;   // MOVE RIGHT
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
        int key = 40;
        PrintStaircaseSearch(matrix, key);
    }
}
// Search in sorted matrix by the staircase approach by the left bottom corner element.