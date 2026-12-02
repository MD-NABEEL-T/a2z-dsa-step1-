// System.out.println(Integer.toBinaryString(13)); // Outputs: 1101


public class convertdectobin {
    public static void main(String[] args) {
        int x=13;
        String res="";
        while(x!=1){
            if(x%2!=0)res +="1";
            else res +="0";
            x=x/2;
        }
        res+="1";
        System.out.println(res);
        int i=0;
        int n=res.length()-1;
        String fin_result="";
        while(n>=0){
            fin_result+=res.charAt(n);
            n--;
        }
        System.out.println(fin_result);
    }
}

// more cleaner code

public class ConvertDecToBin {
    public static void main(String[] args) {
        int x = 13;

        if (x == 0) {
            System.out.println("0");
            return;
        }

        StringBuilder res = new StringBuilder();
        while (x > 0) {
            res.append(x % 2);
            x /= 2;
        }

        // Reverse the remainders to get the final binary string
        System.out.println(res.reverse().toString());
    }
}
