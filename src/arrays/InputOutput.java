package arrays;

import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) {
        int nums[] = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i=0;i<5;i++){
            nums[i] = sc.nextInt();
        }

        //printing array output

        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]+"\n");
        }

    }
}
