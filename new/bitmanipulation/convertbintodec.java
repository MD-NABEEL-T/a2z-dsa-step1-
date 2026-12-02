import java.util.*;
// i wrote it man wowwwwwwww.
public class convertbintodec {
    public static void main(String[] args) {
        // 1101 base 2    --->   13 base 10
        int s=1101;
        int i=0;
        int result=0;
        while(s>0){
            int rem=s%10;
            int val=(int) Math.pow(2,i++) * rem;
            result+=val;
            s=s/10;
        }
        System.out.println(result);
    }
}