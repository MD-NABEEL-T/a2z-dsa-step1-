// class Solution {
//     int digitCount(int num){
//         int value=0;
//         while(num>0){
//             int lastDigit=num%10;
//             value+=lastDigit;
//             num=num/10;
//         }
//         return value;
//     }
//     long checkMatch(int i,int j){
//         int digi=digitCount(i);
//         int digj=digitCount(j);
//         if(digi==digj){
//             return 1;
//         }
//         else return 0;
        
//     }
    
//     public long countPairs(int[] nums, int d) {
//         int n=nums.length;
//         long result=0;
//         if(n==1){return result;}
//         for(int i=0;i<n;i++){
//             int j=i+d;
//             while(j<n){
//                 result+=checkMatch(nums[i],nums[j]);
//                 j++;
//             }
//         }
//         return result;
//     }
// }

public class Solution{
        int digitCount(int num){
        int value=0;
        while(num>0){
            int lastDigit=num%10;
            value+=lastDigit;
            num=num/10;
        }
        return value;
    }
    public long countPairs(int[] nums,int d){
        int n=nums.length;
        long result=0;
        
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int j=d;j<n;j++){
            int leftSum=digitCount(nums[j-d]);
            map.put(leftSum,map.getOrDefault(leftSum,0)+1);

            int rightSum=digitCount(nums[j]);
            result+=map.getOrDefault(rightSum,0);
        }
        return result;
    }
}

