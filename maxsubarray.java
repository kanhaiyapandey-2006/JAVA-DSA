import java.util.*;
public class maxsubarray{
    public static void subarray(int array[]){
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0; i<array.length; i++){
            int start=i;
            for(int j=i; j<array.length; j++){
                 int end=j;
                 currsum=0;
                 for(int k=start; k<=end; k++){
                    currsum+=array[k];
                 }
                 System.out.println(currsum);
                 if(maxsum<currsum){
                    maxsum = currsum;
                 }
            }
        }
        System.out.println("Maxsum : "+maxsum);
    }
    public static void main(String[]args){
        int array[]={2,4,6,8,10};
        subarray(array);
    }
}
