import java.util.*;
public class CustomPower {
    public static long power(int base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(power(2, 3)); // Outputs: 8
        // since power function returns in double so we type cast it 
        int a=(int) Math.pow(2,3);
        System.out.println(a);
    }
}
