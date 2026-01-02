import java.util.Scanner;

public class TransposeOf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        int N = sc.nextInt();

        int matrixs[][] = new int[M][N];

        for(int i=0;i<M;i++){
            for(int j=0;j<N;j++){
                matrixs[i][j] = sc.nextInt();
            }
        }
        System.out.println("The Transpose is : ");
        for(int j=0;j<M;j++){
            for(int i=0;i<N;i++){
                System.out.print(matrixs[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
// Enter in terminal No of row and col = 2 2
//                                       3 5
//                                       8 9