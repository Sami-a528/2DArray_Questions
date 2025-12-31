import java.util.Scanner;

public class SearchIn2D {
    public static boolean SearchData(int matrix[][],int key) {
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j] == key){
                    System.out.println("Key is found at Cell ("+i+","+j+")");
                    return true;
                }
            }
        }
        System.out.println("Key not Found");
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[3][3];
        int n=matrix.length;
        int m=matrix[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        //Output
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        sc.close(); //Type 1 2 3 4 5 6 7 8 9 in terminal
        SearchData(matrix,5);
    }
}
