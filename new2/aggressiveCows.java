import java.util.*;
public class aggressiveCows {
    static boolean canPlace(int arr[],int dist,int totalCows){
        int countCow=1;
        int last=arr[0];

        for(int j=0;j<arr.length;j++){
            if((arr[j]-last)>=dist){
                countCow++;
                last=arr[j];
            }
        }
        if(countCow>=totalCows)return true;
        else return false;
    }
    public static void main(String[] args) {
        int arr[]={0,3,4,7,10,9};
        int cows=4;
        // Sort it first 

        Arrays.sort(arr);

        int min=arr[0];
        int max=arr[arr.length-1];

        for(int i=1;i<=max-min;i++){
            if(canPlace(arr,i,cows)==true){
                continue;
            }
            else{
                System.out.println(i-1);
                return;
            }
        }
        
    }
}