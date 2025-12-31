public class PracticQ1 {
    public static void main(String[] args) {
        int nums[][] = {
            {1, 4, 9},
            {11, 4, 3},
            {2, 2, 3}
        };
        int sum = 0;
        for(int i=0;i<nums.length;i++){
            sum += nums[i][0];
        }
        System.out.println("the Sum is = "+sum);
    }
}
// Sum of 1st column
