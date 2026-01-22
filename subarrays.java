import java.util.*;
public class subarrays{
    public static void subarray(int array[]){
        int total_subarrays=0;
        for(int i=0; i<array.length; i++){
            int start=i;
            for(int j=i; j<array.length; j++){
                 int end=j;
                 for(int k=start; k<=end; k++){
                    System.out.print(array[k]+" ");
                 }
                 total_subarrays++;
                 System.out.println();
            }
            System.out.println();
        }
        System.out.println("total number of subarray : "+total_subarrays);
    }
    public static void main(String[]args){
        int array[]={2,4,6,8,10};
        subarray(array);
    }
}
