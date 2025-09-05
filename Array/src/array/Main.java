package array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {-1, 2, 1, -4};
        Arrays.sort(numbers);
        
        int left = 0, right = numbers.length - 1;
        int closestSum = Integer.MAX_VALUE;
        int resultLeft = 0, resultRight = 0;
        
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (Math.abs(sum) < Math.abs(closestSum)) {
                closestSum = sum;
                resultLeft = left;
                resultRight = right;
            }
            
            if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }
        
        System.out.println("The pair with sum closest to zero: (" + numbers[resultLeft] + ", " + numbers[resultRight] + ")");
    }
}




































