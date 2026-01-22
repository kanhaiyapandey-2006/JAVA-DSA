import java.util.*;

public class Reverse {

    public static void Revarray(int nums[]) {
        int first = 0, last = nums.length - 1;

        while (first < last) {
            int temp = nums[last];
            nums[last] = nums[first];
            nums[first] = temp;

            first++;
            last--;
        }
    }

    public static void main(String[] args) {
        int nums[] = {2, 4, 5, 8, 10};

        Revarray(nums);

        System.out.println("Reversed array:");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
 